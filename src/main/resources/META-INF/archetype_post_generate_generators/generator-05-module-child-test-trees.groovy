// -----------------------------------------------------------------------------

// GENERATOR-05-MODULE-CHILD-TEST-TREES.GROOVY --------------------------------
// TEST TREE COPY -------------------------------------------------------------
// Copies src/test/java and src/test/resources from the sandbox to the parent.
// The contracts/ folder of src/test/resources is handled by generator-06, so
// the generic tree copy skips it. Defines functions only: the handler decides
// when to call them.

def int moduleChildCopyTestTrees(Path sandbox, Path parentRoot, Path journalFile) {

    int copied = 0

    Path sourceJava = sandbox.resolve('src').resolve('test').resolve('java')
    Path targetJava = parentRoot.resolve('src').resolve('test').resolve('java')
    copied += moduleChildCopyDirectory(sourceJava, targetJava, journalFile)

    Path sourceResources = sandbox.resolve('src').resolve('test').resolve('resources')
    Path targetResources = parentRoot.resolve('src').resolve('test').resolve('resources')
    copied += moduleChildCopyDirectoryExcluding(sourceResources, targetResources, 'contracts', journalFile)

    return copied
}