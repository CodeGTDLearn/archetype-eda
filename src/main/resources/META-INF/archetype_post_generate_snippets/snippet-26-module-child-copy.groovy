// -----------------------------------------------------------------------------

// SNIPPET-26-MODULE-CHILD-COPY.GROOVY ----------------------------------------
// SELECTIVE COPY + HASH ------------------------------------------------------
// Copies the domain tree, the two test trees and the contract to the parent.
// The content is preserved byte a byte and a SHA-256 hash is checked between
// source and destination. Existing top directories abort with MOD-04; existing
// target files abort with MOD-06. Every created path is journalled, so the
// handler can roll back exactly what this execution created.

def void moduleChildEnsureDir(Path dir, Path journalFile) {
    if (dir == null || dir.toFile().exists()) return
    moduleChildEnsureDir(dir.parent, journalFile)
    dir.toFile().mkdirs()
    moduleChildJournalAppend(journalFile, 'dir', dir.toString())
}

def void moduleChildCopyFile(Path source, Path target, Path journalFile) {
    if (target.toFile().exists()) {
        abortModule('MOD-06', target.toString())
    }
    moduleChildEnsureDir(target.parent, journalFile)
    target.toFile().bytes = source.toFile().bytes
    moduleChildJournalAppend(journalFile, 'file', target.toString())
}

def int moduleChildCopyDirectory(Path sourceDir, Path targetDir, Path journalFile) {
    if (sourceDir == null || !sourceDir.toFile().isDirectory()) return 0
    int copied = 0
    sourceDir.toFile().eachFileRecurse { File entry ->
        if (entry.isFile()) {
            Path relative = sourceDir.relativize(entry.toPath())
            moduleChildCopyFile(entry.toPath(), targetDir.resolve(relative), journalFile)
            copied++
        }
    }
    return copied
}

def int moduleChildCopyDirectoryExcluding(Path sourceDir, Path targetDir, String excludedTopFolder, Path journalFile) {
    if (sourceDir == null || !sourceDir.toFile().isDirectory()) return 0
    int copied = 0
    sourceDir.toFile().eachFileRecurse { File entry ->
        if (entry.isFile()) {
            Path relative = sourceDir.relativize(entry.toPath())
            boolean excluded = relative.nameCount > 1 && relative.getName(0).toString() == excludedTopFolder
            if (!excluded) {
                moduleChildCopyFile(entry.toPath(), targetDir.resolve(relative), journalFile)
                copied++
            }
        }
    }
    return copied
}

/** SHA-256 over the sorted relative paths plus the bytes of each file. */
def String moduleChildTreeHash(Path root) {
    if (root == null || !root.toFile().isDirectory()) return ''

    def digest = java.security.MessageDigest.getInstance('SHA-256')
    List<Path> files = []
    root.toFile().eachFileRecurse { File entry ->
        if (entry.isFile()) files << root.relativize(entry.toPath())
    }
    files.sort { it.toString() }.each { Path relative ->
        digest.update(relative.toString().getBytes('UTF-8'))
        digest.update((byte) 0)
        digest.update(root.resolve(relative).toFile().bytes)
    }
    return digest.digest().encodeHex().toString()
}

/**
 * Copies the four inclusion targets and returns the data used by the report.
 * The contract is copied by generator-06 and the test trees by generator-05.
 */
def Map moduleChildCopy(Map parent, Map sandboxInfo, String domainFolder, Path journalFile) {

    Path parentRoot = parent.parentRoot
    Path sandbox = sandboxInfo.path
    Path domainSource = parent.domainTree

    Path groupFolder = parentRoot.resolve('src').resolve('main').resolve('java')
    parent.groupId.split('\\.').each { String part -> groupFolder = groupFolder.resolve(part) }
    Path domainTarget = groupFolder.resolve(domainFolder)

    if (domainTarget.toFile().exists()) {
        abortModule('MOD-04', domainTarget.toString())
    }

    int fileCount = 0
    fileCount += moduleChildCopyDirectory(domainSource, domainTarget, journalFile)
    fileCount += moduleChildCopyTestTrees(sandbox, parentRoot, journalFile)

    Map contract = moduleChildCopyContract(sandbox, parentRoot, domainFolder, journalFile)
    fileCount += 1

    String sourceHash = moduleChildTreeHash(domainSource)
    String targetHash = moduleChildTreeHash(domainTarget)
    if (sourceHash != targetHash) {
        abortModule('MOD-06', 'hash divergente em ' + domainTarget)
    }

    return [
            targets      : ['domain', 'test-java', 'test-resources', 'contract'],
            fileCount    : fileCount,
            contractFile : contract.target,
            domainTarget : domainTarget,
            groupPackage : parent.groupId + '.' + domainFolder
    ]
}