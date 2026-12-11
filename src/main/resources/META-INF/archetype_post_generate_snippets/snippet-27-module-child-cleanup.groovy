// -----------------------------------------------------------------------------

// SNIPPET-27-MODULE-CHILD-CLEANUP.GROOVY -------------------------------------
// SAFE SANDBOX CLEANUP -------------------------------------------------------
// Removes the sandbox only when the path is safe: canonical, prefixed with
// `archetype-sandbox-`, inside java.io.tmpdir and never the parent project, a
// disk root or the home directory. A failed removal aborts with MOD-09 and
// reports the path for manual removal.

def boolean moduleChildCleanupSandbox(Path sandbox, Path tempRoot, Path parentRoot, boolean throwOnUnsafe = true) {

    if (sandbox == null || !sandbox.toFile().exists()) return true

    Path canonical = sandbox.toAbsolutePath().normalize()
    try {
        canonical = sandbox.toFile().getCanonicalFile().toPath()
    } catch (Exception ignored) {
        // keeps the absolute normalised path
    }

    String name = sandbox.fileName == null ? '' : sandbox.fileName.toString()
    boolean safe = name.startsWith('archetype-sandbox-') &&
            tempRoot != null && canonical.startsWith(tempRoot) &&
            (canonical.root == null || canonical != canonical.root) &&
            canonical != Paths.get(System.getProperty('user.home')).toAbsolutePath().normalize() &&
            (parentRoot == null || canonical != parentRoot.toAbsolutePath().normalize())

    if (!safe) {
        if (throwOnUnsafe) {
            abortModule('MOD-05', sandbox.toString())
        }
        return false
    }

    boolean removed = deleteFolder(sandbox.toFile())
    if (!removed && sandbox.toFile().exists()) {
        abortModule('MOD-09', sandbox.toString())
    }
    return removed
}