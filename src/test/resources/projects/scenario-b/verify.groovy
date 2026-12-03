/**
 * verify.groovy - cenario B do README (secao 7.2).
 *
 * Espelho automatizado: array-enum de topo (Status), objeto aninhado filho
 * (DetalhesCategoria) e neto (FabricanteOrigem), com enum aninhado TipoOrigem.
 */
def _basedir = null
try { _basedir = basedir } catch (Throwable t) { _basedir = null }
if (_basedir == null) _basedir = System.getProperty('basedir')
if (_basedir == null) throw new IllegalStateException("verify.groovy: basedir not bound")

def expectedArtifactId = 'scenario-b'
def packagePath = 'it/pkg/produto'
def nestedPath = "${packagePath}/nested"
def basedirFile = new File(_basedir as String)
def projectRoot = new File(basedirFile, "project/${expectedArtifactId}")
if (!projectRoot.exists()) projectRoot = basedirFile

def fail = { String message -> throw new IllegalStateException("verify.groovy: " + message) }

// ---------------------------------------------------------------------------
// 1) The entity: top-level enum by simple name; nested POJO by FQN
// ---------------------------------------------------------------------------
def entityFile = new File(projectRoot, "src/main/java/${packagePath}/Produto.java")
if (!entityFile.isFile()) fail("generated entity not found: ${entityFile.path}")
def entity = entityFile.getText("UTF-8")

if (!(entity =~ /private\s+Status\s+status\s*;/).find()) fail("the entity lost the enum attribute 'status:Status'")
if (!(entity =~ /(?s)@Transient\s+private\s+it\.pkg\.produto\.nested\.DetalhesCategoria\s+detalhesCategoria\s*;/).find()) {
    fail("the entity does not mark 'detalhesCategoria' @Transient with the FQN")
}
if (!entity.contains("import jakarta.persistence.Transient;")) fail("the entity does not import jakarta.persistence.Transient")
if (entity.contains("import it.pkg.produto.nested.")) fail("the entity must NOT import a nested type (it uses the FQN)")
if (entity =~ /@Transient\s+private\s+Status\s+status\s*;/) fail("a top-level enum field MUST NOT be @Transient")

// ---------------------------------------------------------------------------
// 2) The nested POJOs and the nested enum live in the 'nested' subpackage
// ---------------------------------------------------------------------------
def detalhesFile = new File(projectRoot, "src/main/java/${nestedPath}/DetalhesCategoria.java")
def fabricanteFile = new File(projectRoot, "src/main/java/${nestedPath}/FabricanteOrigem.java")
def tipoOrigemFile = new File(projectRoot, "src/main/java/${nestedPath}/TipoOrigem.java")
[detalhesFile, fabricanteFile, tipoOrigemFile].each { File f ->
    if (!f.isFile()) fail("nested type not found: ${f.path}")
}

def detalhes = detalhesFile.getText("UTF-8")
if (!detalhes.contains("package it.pkg.produto.nested;")) fail("DetalhesCategoria does not declare the nested package")
if (!(detalhes =~ /private\s+String\s+nomeCategoria\s*;/).find()) fail("DetalhesCategoria lost 'nomeCategoria'")
if (!(detalhes =~ /private\s+String\s+codigoSetor\s*;/).find()) fail("DetalhesCategoria lost 'codigoSetor'")
if (!(detalhes =~ /private\s+FabricanteOrigem\s+fabricanteOrigem\s*;/).find()) fail("DetalhesCategoria does not reference 'fabricanteOrigem'")

def fabricante = fabricanteFile.getText("UTF-8")
if (!fabricante.contains("package it.pkg.produto.nested;")) fail("FabricanteOrigem does not declare the nested package")
if (!(fabricante =~ /private\s+String\s+nomeEmpresa\s*;/).find()) fail("FabricanteOrigem lost 'nomeEmpresa'")
if (!(fabricante =~ /private\s+String\s+cnpjDistribuidor\s*;/).find()) fail("FabricanteOrigem lost 'cnpjDistribuidor'")
if (!(fabricante =~ /private\s+TipoOrigem\s+tipoOrigem\s*;/).find()) fail("FabricanteOrigem does not reference 'tipoOrigem'")

def tipoOrigem = tipoOrigemFile.getText("UTF-8")
if (!tipoOrigem.contains("package it.pkg.produto.nested;")) fail("TipoOrigem does not declare the nested package")
if (!tipoOrigem.contains("public enum TipoOrigem")) fail("TipoOrigem is not a public enum")
['NACIONAL', 'IMPORTADO'].each { String constant ->
    if (!tipoOrigem.contains(constant)) fail("TipoOrigem lost the constant '${constant}'")
}

// ---------------------------------------------------------------------------
// 3) The top-level enum lives in the entity package
// ---------------------------------------------------------------------------
def statusFile = new File(projectRoot, "src/main/java/${packagePath}/Status.java")
if (!statusFile.isFile()) fail("top-level enum not found: ${statusFile.path}")
def status = statusFile.getText("UTF-8")
if (!status.contains("package it.pkg.produto;")) fail("Status does not declare the entity package")
if (!status.contains("public enum Status")) fail("Status is not a public enum")

return null
