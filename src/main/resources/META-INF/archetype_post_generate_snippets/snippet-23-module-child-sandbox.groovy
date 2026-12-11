// -----------------------------------------------------------------------------

// SNIPPET-23-MODULE-CHILD-SANDBOX.GROOVY -------------------------------------
// SANDBOX VALIDATION ---------------------------------------------------------
// The sandbox is the generated module root. It must be canonical, carry the
// `archetype-sandbox-` prefix, live inside java.io.tmpdir and never be a disk
// root, the home directory or the parent project itself (MOD-05). The four
// required trees must exist (MOD-12).

def Map moduleChildValidateSandbox(Path sandbox, Path tempRoot, Path parentRoot) {

    if (sandbox == null) {
        abortModule('MOD-05', 'sandbox ausente')
    }

    Path canonical = sandbox.toAbsolutePath().normalize()
    try {
        canonical = sandbox.toFile().getCanonicalFile().toPath()
    } catch (Exception ignored) {
        // keeps the absolute normalised path
    }

    String name = sandbox.fileName == null ? '' : sandbox.fileName.toString()
    if (!name.startsWith('archetype-sandbox-')) {
        abortModule('MOD-05', sandbox.toString())
    }

    if (tempRoot == null || !canonical.startsWith(tempRoot)) {
        abortModule('MOD-05', sandbox.toString())
    }

    Path diskRoot = canonical.root
    if (diskRoot != null && canonical == diskRoot) {
        abortModule('MOD-05', sandbox.toString())
    }

    Path home = Paths.get(System.getProperty('user.home')).toAbsolutePath().normalize()
    if (canonical == home) {
        abortModule('MOD-05', sandbox.toString())
    }

    if (parentRoot != null && canonical == parentRoot.toAbsolutePath().normalize()) {
        abortModule('MOD-05', sandbox.toString())
    }

    boolean hasTestJava = sandbox.resolve('src').resolve('test').resolve('java').toFile().isDirectory()
    boolean hasTestResources = sandbox.resolve('src').resolve('test').resolve('resources').toFile().isDirectory()
    if (!hasTestJava || !hasTestResources) {
        abortModule('MOD-12', 'arvore obrigatoria incompleta em ' + sandbox)
    }

    return [path: sandbox, canonical: canonical, name: name]
}