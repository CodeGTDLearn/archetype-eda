// -----------------------------------------------------------------------------

// GENERATOR-07-MODULE-CHILD-PACKAGE-REWRITE.GROOVY ---------------------------
// PACKAGE REWRITE ------------------------------------------------------------
// Rewrites `package` and the imports of every copied .java to the parent
// package <groupId do pai>.<domínio>. Test-tree files are also relocated from
// the sandbox package folder to the parent package folder. A conflict with an
// existing target file aborts with MOD-06 and the handler rolls back.

/** Package declared by the domain root entity, or by the first nested .java. */
def String moduleChildDetectPackage(Path dir) {
    if (dir == null || !dir.toFile().isDirectory()) return null

    File[] rootFiles = dir.toFile().listFiles()
    if (rootFiles != null) {
        for (File entry : rootFiles) {
            if (entry.isFile() && entry.name.endsWith('.java')) {
                def matcher = (entry.getText('UTF-8') =~ /(?m)^\s*package\s+([^;\s]+)\s*;/)
                if (matcher.find()) return matcher.group(1)
            }
        }
    }

    String found = null
    dir.toFile().eachFileRecurse { File entry ->
        if (found == null && entry.isFile() && entry.name.endsWith('.java')) {
            def matcher = (entry.getText('UTF-8') =~ /(?m)^\s*package\s+([^;\s]+)\s*;/)
            if (matcher.find()) found = matcher.group(1)
        }
    }
    return found
}

/** Rewrites the package declaration and the imports of the old package. */
def String moduleChildRewritePackageText(String text, String oldPackage, String newPackage) {
    def packagePattern = java.util.regex.Pattern.compile(
            '(?m)^(\\s*)package\\s+' + java.util.regex.Pattern.quote(oldPackage) + '((?:\\.[^;\\s]+)?)\\s*;')
    String rewritten = packagePattern.matcher(text).replaceAll('$1package ' + newPackage + '$2;')

    def importPattern = java.util.regex.Pattern.compile(
            '(?m)^(\\s*)import\\s+' + java.util.regex.Pattern.quote(oldPackage) + '\\.([^;\\s]+)\\s*;')
    rewritten = importPattern.matcher(rewritten).replaceAll('$1import ' + newPackage + '.$2;')

    return rewritten
}

def int moduleChildRewritePackages(Map parent, Map copyResult, Path journalFile) {

    Path parentRoot = parent.parentRoot
    Path domainTarget = copyResult.domainTarget
    String oldPackage = moduleChildDetectPackage(domainTarget)
    if (oldPackage == null) return 0

    String newPackage = copyResult.groupPackage
    int changed = 0

    [parentRoot.resolve('src').resolve('main').resolve('java'),
     parentRoot.resolve('src').resolve('test').resolve('java')].each { Path root ->

        if (!root.toFile().isDirectory()) return

        List<Path> files = []
        root.toFile().eachFileRecurse { File entry ->
            if (entry.isFile() && entry.name.endsWith('.java')) files << entry.toPath()
        }

        Path oldPackagePath = Paths.get(oldPackage.replace('.', '/'))
        Path newPackagePath = Paths.get(newPackage.replace('.', '/'))

        files.each { Path file ->
            String text = file.toFile().getText('UTF-8')
            def packageMatcher = (text =~ /(?m)^\s*package\s+([^;\s]+)\s*;/)
            if (!packageMatcher.find()) return
            String filePackage = packageMatcher.group(1)
            if (filePackage != oldPackage && !filePackage.startsWith(oldPackage + '.')) return

            String rewritten = moduleChildRewritePackageText(text, oldPackage, newPackage)

            Path target = file
            Path relative = root.relativize(file)
            if (relative.startsWith(oldPackagePath)) {
                Path suffix = oldPackagePath.relativize(relative)
                target = root.resolve(newPackagePath).resolve(suffix)
            }

            if (target != file) {
                if (target.toFile().exists()) {
                    abortModule('MOD-06', target.toString())
                }
                moduleChildEnsureDir(target.parent, journalFile)
            }

            target.toFile().setText(rewritten, 'UTF-8')

            if (target != file) {
                moduleChildJournalAppend(journalFile, 'file', target.toString(), moduleChildFileHash(target), 'relocated')
                file.toFile().delete()
            } else {
                moduleChildJournalUpdate(journalFile, target.toString(), moduleChildFileHash(target), 'rewritten')
            }
            changed++
        }
    }

    return changed
}