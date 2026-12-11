// -----------------------------------------------------------------------------

// BODY-15-MODULE-CHILD-INCLUSIONS.GROOVY ------------------------------------
// SELECTIVE COPY DATA --------------------------------------------------------
// Only these four targets travel from the sandbox to the parent. The three
// exclusions are configuration of the CHILD module and must never overwrite
// the parent project.

def module_child_inclusions = [
        'domain',
        'test-java',
        'test-resources',
        'contract'
]

def module_child_exclusions = [
        'pom.xml',
        'ApiStarter.java',
        'config/**'
]