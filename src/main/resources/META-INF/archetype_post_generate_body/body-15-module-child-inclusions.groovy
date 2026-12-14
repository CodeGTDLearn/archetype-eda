// -----------------------------------------------------------------------------

// BODY-15-MODULE-CHILD-INCLUSIONS.GROOVY ------------------------------------
// SELECTIVE COPY DATA --------------------------------------------------------
// Only these four targets travel from the sandbox to the parent. The nine
// exclusions are identity of the CHILD module and must never overwrite the
// parent project; the domain `config/` is content, not identity.

def module_child_inclusions = [
        'domain',
        'test-java',
        'test-resources',
        'contract'
]

def module_child_exclusions = [
        'pom.xml',
        '**/ApiStarter.java',
        'src/test/resources/application.properties',
        'src/test/resources/application.yml',
        'src/test/resources/application.yaml',
        'src/test/resources/banner.txt',
        'src/test/resources/logback.xml',
        'src/test/resources/logback-spring.xml',
        'src/test/resources/contracts/**'
]