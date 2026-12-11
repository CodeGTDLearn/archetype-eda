// -----------------------------------------------------------------------------

// BODY-09-MODULE-CHILD-PATHS.GROOVY -----------------------------------------
// PARENT PROJECT PATHS (domain-child only) -----------------------------------
// The parent is the FIRST pom.xml found walking up from the directory above
// the sandbox. The walk does not continue after the first pom on purpose:
// a non domain-root parent aborts with MOD-02 instead of copying the domain
// into the wrong project.
//
// Everything stays null for domain-root: the root flow never touches a parent.

def module_child_destination = projectRootFolder
def module_child_parent_root = null
def module_child_pom_path = null
def module_child_parent_group_id = null
def module_child_parent_artifact_id = null
def module_child_parent_version = null
def module_child_target_domain_dir = null
def module_child_parent_test_java = null
def module_child_parent_test_resources = null
def module_child_parent_contract_file = null

String module_child_domain_folder = "${properties?.entity_package_name}".trim()
if (module_child_domain_folder == 'null') module_child_domain_folder = ''

boolean module_child_is_enabled = module_type_normalize(properties?.moduleType) == 'domain-child'

if (module_child_is_enabled) {

    Path current = module_child_destination.parent
    while (current != null) {
        Path candidate = current.resolve('pom.xml')
        if (candidate.toFile().isFile()) {
            module_child_pom_path = candidate
            module_child_parent_root = current
            break
        }
        current = current.parent
    }

    if (module_child_pom_path != null) {
        String pomText = module_child_pom_path.toFile().getText('UTF-8')
        def groupMatcher = (pomText =~ /<groupId>\s*([^<\s]+)\s*<\/groupId>/)
        def artifactMatcher = (pomText =~ /<artifactId>\s*([^<\s]+)\s*<\/artifactId>/)
        def versionMatcher = (pomText =~ /<version>\s*([^<\s]+)\s*<\/version>/)
        module_child_parent_group_id = groupMatcher.find() ? groupMatcher.group(1).trim() : null
        module_child_parent_artifact_id = artifactMatcher.find() ? artifactMatcher.group(1).trim() : null
        module_child_parent_version = versionMatcher.find() ? versionMatcher.group(1).trim() : null

        Path parentJavaRoot = module_child_parent_root.resolve('src').resolve('main').resolve('java')
        Path parentTestJavaRoot = module_child_parent_root.resolve('src').resolve('test').resolve('java')
        Path parentTestResourcesRoot = module_child_parent_root.resolve('src').resolve('test').resolve('resources')

        if (module_child_parent_group_id != null && !module_child_parent_group_id.isEmpty()) {
            Path groupFolder = parentJavaRoot
            module_child_parent_group_id.split('\\.').each { String part -> groupFolder = groupFolder.resolve(part) }
            module_child_target_domain_dir = groupFolder.resolve(module_child_domain_folder)
        }

        module_child_parent_test_java = parentTestJavaRoot
        module_child_parent_test_resources = parentTestResourcesRoot
        module_child_parent_contract_file = parentTestResourcesRoot
                .resolve('contracts')
                .resolve(module_child_domain_folder)
                .resolve('contract.json')
    }
}