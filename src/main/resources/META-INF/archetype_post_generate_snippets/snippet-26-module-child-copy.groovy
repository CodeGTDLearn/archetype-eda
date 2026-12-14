// -----------------------------------------------------------------------------

// SNIPPET-26-MODULE-CHILD-COPY.GROOVY ----------------------------------------
// SELECTIVE COPY + HASH ------------------------------------------------------
// Copies the domain tree, the two test trees and the contract to the parent.
// The declared exclusion policy is applied to every path relative to the
// sandbox root: the child's build, starter, test-resource identity and generic
// contract stay out; the domain `config/` is content and travels with it.
// The content is preserved byte a byte and a SHA-256 hash
// is checked between origin and destination for EVERY copied pair (domain,
// test java, test resources and contract). Existing top directories abort with
// MOD-04; existing target files abort with MOD-06. Every created path is
// journalled, so the handler can roll back exactly what this execution
// created.

def void moduleChildEnsureDir(Path dir, Path journalFile) {
    if (dir == null || dir.toFile().exists()) return
    moduleChildEnsureDir(dir.parent, journalFile)
    dir.toFile().mkdirs()
    moduleChildJournalAppend(journalFile, 'dir', dir.toString(), '-', 'created')
}

/** Compiles the declared exclusion patterns into Java glob matchers. */
def List<java.nio.file.PathMatcher> moduleChildCompileExclusions(List<String> patterns) {
    if (patterns == null) return []
    def fileSystem = java.nio.file.FileSystems.getDefault()
    return patterns.findAll { it != null && !it.toString().isEmpty() }
            .collect { String pattern -> fileSystem.getPathMatcher('glob:' + pattern) }
}

/** True when the sandbox-relative path matches one of the declared patterns. */
def boolean moduleChildIsExcluded(Path sandboxRoot, Path path,
                                  List<java.nio.file.PathMatcher> matchers) {
    if (sandboxRoot == null || path == null || matchers == null || matchers.isEmpty()) return false
    Path relative = sandboxRoot.relativize(path)
    return matchers.any { it.matches(relative) }
}

def void moduleChildCopyFile(Path source, Path target, Path journalFile, List<Map> pairs) {
    if (target.toFile().exists()) {
        abortModule('MOD-06', target.toString())
    }
    moduleChildEnsureDir(target.parent, journalFile)
    String contentHash = moduleChildFileHash(source)
    target.toFile().bytes = source.toFile().bytes
    moduleChildJournalAppend(journalFile, 'file', target.toString(), contentHash, 'created')
    if (pairs != null) {
        pairs << [source: source, target: target]
    }
}

def int moduleChildCopyDirectory(Path sandboxRoot, Path sourceDir, Path targetDir, Path journalFile,
                                 List<Map> pairs, List<java.nio.file.PathMatcher> matchers) {
    if (sourceDir == null || !sourceDir.toFile().isDirectory()) return 0
    int copied = 0
    sourceDir.toFile().eachFileRecurse { File entry ->
        if (entry.isFile()) {
            if (moduleChildIsExcluded(sandboxRoot, entry.toPath(), matchers)) return
            Path relative = sourceDir.relativize(entry.toPath())
            moduleChildCopyFile(entry.toPath(), targetDir.resolve(relative), journalFile, pairs)
            copied++
        }
    }
    return copied
}

def int moduleChildCopyDirectoryExcluding(Path sourceDir, Path targetDir, String excludedTopFolder,
                                          Path journalFile, List<Map> pairs) {
    if (sourceDir == null || !sourceDir.toFile().isDirectory()) return 0
    int copied = 0
    sourceDir.toFile().eachFileRecurse { File entry ->
        if (entry.isFile()) {
            Path relative = sourceDir.relativize(entry.toPath())
            boolean excluded = relative.nameCount > 1 && relative.getName(0).toString() == excludedTopFolder
            if (!excluded) {
                moduleChildCopyFile(entry.toPath(), targetDir.resolve(relative), journalFile, pairs)
                copied++
            }
        }
    }
    return copied
}

/** SHA-256 over the copied pairs (ordered by target) for one side. */
def String moduleChildPairsHash(List<Map> pairs, String side) {
    def digest = java.security.MessageDigest.getInstance('SHA-256')
    pairs.sort { it.target.toString() }.each { Map pair ->
        digest.update(pair.target.toString().getBytes('UTF-8'))
        digest.update((byte) 0)
        digest.update(pair[side].toFile().bytes)
    }
    return digest.digest().encodeHex().toString()
}

/**
 * Copies the four inclusion targets and returns the data used by the report.
 * The contract is copied by generator-06 and the test trees by generator-05.
 */
def Map moduleChildCopy(Map parent, Map sandboxInfo, String domainFolder, Path journalFile,
                        List<String> exclusionPatterns) {

    Path parentRoot = parent.parentRoot
    Path sandbox = sandboxInfo.path
    Path domainSource = parent.domainTree
    List<java.nio.file.PathMatcher> matchers = moduleChildCompileExclusions(exclusionPatterns)

    Path groupFolder = parentRoot.resolve('src').resolve('main').resolve('java')
    parent.groupId.split('\\.').each { String part -> groupFolder = groupFolder.resolve(part) }
    Path domainTarget = groupFolder.resolve(domainFolder)

    if (domainTarget.toFile().exists()) {
        abortModule('MOD-04', domainTarget.toString())
    }

    List<Map> copiedPairs = []

    int fileCount = 0
    fileCount += moduleChildCopyDirectory(sandbox, domainSource, domainTarget, journalFile, copiedPairs, matchers)
    fileCount += moduleChildCopyTestTrees(sandbox, parentRoot, journalFile, copiedPairs, matchers)

    Map contract = moduleChildCopyContract(sandbox, parentRoot, domainFolder, journalFile, copiedPairs)
    fileCount += 1

    String sourceHash = moduleChildPairsHash(copiedPairs, 'source')
    String targetHash = moduleChildPairsHash(copiedPairs, 'target')
    if (sourceHash != targetHash) {
        abortModule('MOD-06', 'hash divergente na copia para ' + parentRoot)
    }

    return [
            targets      : ['domain', 'test-java', 'test-resources', 'contract'],
            fileCount    : fileCount,
            contractFile : contract.target,
            domainTarget : domainTarget,
            groupPackage : parent.groupId + '.' + domainFolder
    ]
}