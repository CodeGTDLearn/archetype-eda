// -----------------------------------------------------------------------------

// GENERATOR-05-MODULE-CHILD-TEST-TREES.GROOVY --------------------------------
// TEST TREE COPY -------------------------------------------------------------
// Copies src/test/java and src/test/resources from the sandbox to the parent.
// The declared exclusion policy is applied by moduleChildCopyDirectory, using
// the path relative to the sandbox root.
//
// Excluded on purpose by the policy:
//  - contracts/ (generator-06 copies the namespaced contract);
//  - the child's module-identity resources at the test-resources root
//    (application*.properties/yml, banner.txt, logback*.xml): they carry the
//    child's artifactId and would overwrite the parent's own identity.
//
// Defines functions only: the handler decides when to call them.

def int moduleChildCopyTestResources(Path sandbox, Path sourceRoot, Path targetRoot, Path journalFile,
                                     List<Map> pairs, List<java.nio.file.PathMatcher> matchers) {
    return moduleChildCopyDirectory(sandbox, sourceRoot, targetRoot, journalFile, pairs, matchers)
}

def int moduleChildCopyTestTrees(Path sandbox, Path parentRoot, Path journalFile, List<Map> pairs,
                                 List<java.nio.file.PathMatcher> matchers) {

    int copied = 0

    Path sourceJava = sandbox.resolve('src').resolve('test').resolve('java')
    Path targetJava = parentRoot.resolve('src').resolve('test').resolve('java')
    copied += moduleChildCopyDirectory(sandbox, sourceJava, targetJava, journalFile, pairs, matchers)

    Path sourceResources = sandbox.resolve('src').resolve('test').resolve('resources')
    Path targetResources = parentRoot.resolve('src').resolve('test').resolve('resources')
    copied += moduleChildCopyTestResources(sandbox, sourceResources, targetResources, journalFile, pairs, matchers)

    return copied
}