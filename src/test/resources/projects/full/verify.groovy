/**
 * verify.groovy - FR: o modulo `full` nao tem JWT e o exemplo administrativo permanece.
 *
 * O `full` deixou de ser o cenario com JWT ligado. Este hook verifica o lado da
 * GERACAO:
 *   1. a pasta de autenticacao nao existe;
 *   2. o par de chaves appJwt.key/appJwt.pub nao foi copiado;
 *   3. a configuracao jwt.* nao existe;
 *   4. AdminCredentials e admin_credentials.* continuam presentes.
 */
def _basedir = null
try { _basedir = basedir } catch (Throwable t) { _basedir = null }
if (_basedir == null) _basedir = System.getProperty('basedir')
if (_basedir == null) throw new IllegalStateException("verify.groovy: basedir not bound")

def expectedArtifactId = 'full'
def basedirFile = new File(_basedir as String)
def projectRoot = new File(basedirFile, "project/${expectedArtifactId}")
if (!projectRoot.exists()) projectRoot = basedirFile

def resourcesDir = new File(projectRoot, 'src/main/resources')
def authDir = new File(projectRoot, 'src/main/java/it/pkg/myentity/config/authentication')
def keyFile = new File(resourcesDir, 'security/appJwt.key')
def pubFile = new File(resourcesDir, 'security/appJwt.pub')

if (authDir.exists()) {
    throw new IllegalStateException(
        "verify.groovy: the authentication package was NOT removed: ${authDir.path}")
}
if (keyFile.isFile()) {
    throw new IllegalStateException(
        "verify.groovy: the JWT private key was copied: ${keyFile.path}")
}
if (pubFile.isFile()) {
    throw new IllegalStateException(
        "verify.groovy: the JWT public key was copied: ${pubFile.path}")
}

def appProperties = new File(resourcesDir, 'application.properties')
if (!appProperties.isFile()) {
    throw new IllegalStateException(
        "verify.groovy: application.properties not found: ${appProperties.path}")
}
def appPropertiesSource = appProperties.getText("UTF-8")
if (appPropertiesSource.contains('jwt.private.key') ||
        appPropertiesSource.contains('jwt.public.key')) {
    throw new IllegalStateException(
        "verify.groovy: application.properties still declares jwt.* keys")
}
def appYml = new File(resourcesDir, 'application.yml')
if (appYml.isFile() && (appYml.getText("UTF-8").contains('jwt.private.key') ||
        appYml.getText("UTF-8").contains('jwt.public.key'))) {
    throw new IllegalStateException(
        "verify.groovy: application.yml still declares jwt.* keys")
}

def adminClass = new File(projectRoot,
        'src/main/java/it/pkg/myentity/config/properties/credentials/AdminCredentials.java')
if (!adminClass.isFile()) {
    throw new IllegalStateException(
        "verify.groovy: AdminCredentials was removed: ${adminClass.path}")
}
def adminProperties = new File(resourcesDir, 'protected_properties/admin_credentials.properties')
def adminYml = new File(resourcesDir, 'protected_properties/admin_credentials.yml')
if (!adminProperties.isFile() && !adminYml.isFile()) {
    throw new IllegalStateException(
        "verify.groovy: admin_credentials.properties/.yml is missing")
}

// ---------------------------------------------------------------------------
// Contract schema test: this profile does not persist a contract, so the
// generated application must NOT carry the orphan test package.
// ---------------------------------------------------------------------------
def _contractGateBase = null
try { _contractGateBase = basedir } catch (Throwable ignored) { _contractGateBase = System.getProperty('basedir') }
def _contractGateRoot = new File(_contractGateBase as String)
def _contractGateProjects = []
if (new File(_contractGateRoot, 'project').isDirectory()) {
    new File(_contractGateRoot, 'project').eachDir { _cgProject -> _contractGateProjects << _cgProject }
} else {
    _contractGateProjects << _contractGateRoot
}
_contractGateProjects.each { _cgProject ->
    def _cgTestJava = new File(_cgProject, 'src/test/java')
    if (!_cgTestJava.isDirectory()) return
    def _cgOrphanDirs = []
    _cgTestJava.eachFileRecurse { _cgFile ->
        if (_cgFile.isDirectory() && _cgFile.name == 'contract'
                && _cgFile.path.replace('\\', '/').contains('/src/test/java/')) {
            _cgOrphanDirs << _cgFile
        }
    }
    if (!_cgOrphanDirs.isEmpty()) {
        throw new IllegalStateException(
            "verify.groovy: orphan contract schema test package in ${_cgProject.path}: ${_cgOrphanDirs*.path}")
    }
}

return null
