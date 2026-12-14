// verify.groovy - FR: o modulo full nao tem autenticacao nem pasta security.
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
def securityDir = new File(resourcesDir, 'security')

if (authDir.exists()) {
    throw new IllegalStateException(
        "verify.groovy: the authentication package was NOT removed: ${authDir.path}")
}
if (securityDir.exists()) {
    throw new IllegalStateException(
        "verify.groovy: the security folder was copied: ${securityDir.path}")
}

def appProperties = new File(resourcesDir, 'application.properties')
if (!appProperties.isFile()) {
    throw new IllegalStateException(
        "verify.groovy: application.properties not found: ${appProperties.path}")
}
def appPropertiesSource = appProperties.getText("UTF-8")
if (appPropertiesSource.contains('private.key') ||
        appPropertiesSource.contains('public.key')) {
    throw new IllegalStateException(
        "verify.groovy: application.properties still declares key paths")
}
def appYml = new File(resourcesDir, 'application.yml')
if (appYml.isFile() && (appYml.getText("UTF-8").contains('private.key') ||
        appYml.getText("UTF-8").contains('public.key'))) {
    throw new IllegalStateException(
        "verify.groovy: application.yml still declares key paths")
}

def credentialsDir = new File(projectRoot,
        'src/main/java/it/pkg/myentity/config/properties/credentials')
if (credentialsDir.exists()) {
    throw new IllegalStateException(
        "verify.groovy: the credentials folder was copied: ${credentialsDir.path}")
}
def adminCredentialFiles = []
resourcesDir.eachFileRecurse { File entry ->
    if (entry.isFile() && entry.name.startsWith('admin_credentials.')) {
        adminCredentialFiles << entry
    }
}
if (!adminCredentialFiles.isEmpty()) {
    throw new IllegalStateException(
        "verify.groovy: administrative credential files were copied: ${adminCredentialFiles*.path}")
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
