// -----------------------------------------------------------------------------

// SNIPPET-22-MODULE-CHILD-PARENT.GROOVY --------------------------------------
// PARENT VALIDATION ----------------------------------------------------------
// Validates the parent project discovered by body-09. The first pom.xml above
// the destination decides: it must be a domain-root with coordinates, test
// dependencies and an active enable_folder_src_test_java. The search never
// continues past the first pom (MOD-02).

/**
 * Finds the domain tree inside the sandbox: the first directory named
 * <domainFolder> below src/main/java.
 */
def Path moduleChildFindDomainTree(Path sandbox, String domainFolder) {
    if (sandbox == null || domainFolder == null || domainFolder.isEmpty()) return null
    Path javaRoot = sandbox.resolve('src').resolve('main').resolve('java')
    if (!javaRoot.toFile().isDirectory()) return null

    Path found = null
    javaRoot.toFile().eachFileRecurse { File entry ->
        if (found == null && entry.isDirectory() && entry.name == domainFolder) {
            found = entry.toPath()
        }
    }
    return found
}

/**
 * Validates the parent and returns the resolved coordinates.
 * Aborts with MOD-01 (no pom), MOD-02 (wrong parent/coordinates),
 * MOD-03 (missing domain tree) or MOD-12 (test flag/dependencies).
 */
def Map moduleChildValidateParent(Path parentRoot, Path pomPath, Path sandbox,
                                  String domainFolder, String flagSrcTestJava) {

    if (pomPath == null || parentRoot == null) {
        abortModule('MOD-01', 'destino sem pom.xml acima')
    }

    String pomText = pomPath.toFile().getText('UTF-8')

    boolean isDomainRoot = (pomText =~ /<edaModuleType>\s*domain-root\s*<\/edaModuleType>/).find()
    if (!isDomainRoot) {
        abortModule('MOD-02', pomPath.toString())
    }

    def groupMatcher = (pomText =~ /<groupId>\s*([^<\s]+)\s*<\/groupId>/)
    def artifactMatcher = (pomText =~ /<artifactId>\s*([^<\s]+)\s*<\/artifactId>/)
    def versionMatcher = (pomText =~ /<version>\s*([^<\s]+)\s*<\/version>/)

    String groupId = groupMatcher.find() ? groupMatcher.group(1).trim() : null
    String artifactId = artifactMatcher.find() ? artifactMatcher.group(1).trim() : null
    String version = versionMatcher.find() ? versionMatcher.group(1).trim() : null
    if (groupId == null || artifactId == null || version == null) {
        abortModule('MOD-02', 'coordenadas ausentes em ' + pomPath)
    }

    if (flagSrcTestJava != 'true') {
        abortModule('MOD-12', 'enable_folder_src_test_java=false')
    }

    boolean hasStarterTest = pomText.contains('spring-boot-starter-test')
    boolean hasH2 = (pomText =~ /<artifactId>\s*h2\s*<\/artifactId>/).find()
    if (!hasStarterTest || !hasH2) {
        abortModule('MOD-12', 'spring-boot-starter-test/H2 ausente em ' + pomPath)
    }

    Path domainTree = moduleChildFindDomainTree(sandbox, domainFolder)
    if (domainTree == null) {
        abortModule('MOD-03', domainFolder)
    }

    return [parentRoot: parentRoot, pomPath: pomPath, groupId: groupId,
            artifactId: artifactId, version: version, domainTree: domainTree]
}