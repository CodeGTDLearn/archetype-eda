// -----------------------------------------------------------------------------

// GENERATOR-05-MODULE-CHILD-TEST-TREES.GROOVY --------------------------------
// TEST TREE COPY -------------------------------------------------------------
// Copies src/test/java and src/test/resources from the sandbox to the parent.
//
// Excluded on purpose:
//  - the child's config tests (the config classes themselves are not copied);
//  - contracts/ (generator-06 copies the namespaced contract);
//  - the child's module-identity resources at the test-resources root
//    (application*.properties/yml, banner.txt, logback*.xml): they carry the
//    child's artifactId and would overwrite the parent's own identity.
//
// Defines functions only: the handler decides when to call them.

def int moduleChildCopyTestResources(Path sourceRoot, Path targetRoot, Path journalFile,
                                     List<Map> pairs) {
    if (sourceRoot == null || !sourceRoot.toFile().isDirectory()) return 0

    def identityFiles = ['application.properties', 'application.yml', 'application.yaml',
                         'banner.txt', 'logback.xml', 'logback-spring.xml'] as Set

    int copied = 0
    sourceRoot.toFile().eachFileRecurse { File entry ->
        if (entry.isFile()) {
            Path relative = sourceRoot.relativize(entry.toPath())
            if (relative.nameCount == 1 && identityFiles.contains(relative.toString())) return
            if (relative.nameCount > 1 && relative.getName(0).toString() == 'contracts') return
            moduleChildCopyFile(entry.toPath(), targetRoot.resolve(relative), journalFile, pairs)
            copied++
        }
    }
    return copied
}

def int moduleChildCopyTestTrees(Path sandbox, Path parentRoot, Path journalFile, List<Map> pairs) {

    int copied = 0

    Path sourceJava = sandbox.resolve('src').resolve('test').resolve('java')
    Path targetJava = parentRoot.resolve('src').resolve('test').resolve('java')
    copied += moduleChildCopyDirectory(sourceJava, targetJava, journalFile, pairs, true)

    Path sourceResources = sandbox.resolve('src').resolve('test').resolve('resources')
    Path targetResources = parentRoot.resolve('src').resolve('test').resolve('resources')
    copied += moduleChildCopyTestResources(sourceResources, targetResources, journalFile, pairs)

    return copied
}