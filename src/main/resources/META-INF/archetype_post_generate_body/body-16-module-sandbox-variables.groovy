// -----------------------------------------------------------------------------

// BODY-16-MODULE-SANDBOX-VARIABLES.GROOVY -----------------------------------
// SANDBOX, LOCK AND JOURNAL --------------------------------------------------
// The sandbox is the generated module root (request.outputDirectory +
// artifactId). Its parent must live inside java.io.tmpdir and the name must
// start with `archetype-sandbox-`. The lock and the journal live in the parent
// project, never in the sandbox.

Path module_sandbox_path = projectRootFolder
Path module_sandbox_parent = module_sandbox_path.parent
String module_sandbox_name = module_sandbox_path.fileName == null ? '' : module_sandbox_path.fileName.toString()
Path module_sandbox_temp_root = Paths.get(System.getProperty('java.io.tmpdir')).toAbsolutePath().normalize()
try {
    module_sandbox_temp_root = module_sandbox_temp_root.toFile().getCanonicalFile().toPath()
} catch (Exception ignored) {
    // A non-resolvable temp root keeps the absolute normalised form.
}
Path module_sandbox_canonical_path = module_sandbox_path.toAbsolutePath().normalize()

try {
    module_sandbox_canonical_path = module_sandbox_path.toFile().getCanonicalFile().toPath()
} catch (Exception ignored) {
    // A non-resolvable path keeps the absolute normalised form.
}

Path module_sandbox_lock_file = module_child_parent_root == null
        ? null
        : module_child_parent_root.resolve('.archetype-domain-child.lock')

Path module_sandbox_journal_file = module_child_parent_root == null
        ? null
        : module_child_parent_root.resolve('.archetype-domain-child.journal')