/**
 * verify.groovy - cenario C do README (secao 7.3).
 *
 * Espelho automatizado: "status" vira enum de topo; "etiquetas" (minusculas)
 * e "variacoes" (array de objetos) caem em String, sem List/Map e sem nested/.
 */
def _basedir = null
try { _basedir = basedir } catch (Throwable t) { _basedir = null }
if (_basedir == null) _basedir = System.getProperty('basedir')
if (_basedir == null) throw new IllegalStateException("verify.groovy: basedir not bound")

def expectedArtifactId = 'scenario-c'
def packagePath = 'it/pkg/produto'
def basedirFile = new File(_basedir as String)
def projectRoot = new File(basedirFile, "project/${expectedArtifactId}")
if (!projectRoot.exists()) projectRoot = basedirFile

def fail = { String message -> throw new IllegalStateException("verify.groovy: " + message) }

// ---------------------------------------------------------------------------
// 1) The entity keeps the enum and the String fallback for the two arrays
// ---------------------------------------------------------------------------
def entityFile = new File(projectRoot, "src/main/java/${packagePath}/Produto.java")
if (!entityFile.isFile()) fail("generated entity not found: ${entityFile.path}")
def entity = entityFile.getText("UTF-8")

if (!(entity =~ /private\s+Long\s+produtoId\s*;/).find()) fail("the entity lost the technical PK 'produtoId'")
if (!(entity =~ /private\s+String\s+nome_produto\s*;/).find()) fail("the entity lost the attribute 'nome_produto:String'")
if (!(entity =~ /private\s+Double\s+preco\s*;/).find()) fail("the entity lost the attribute 'preco:Double'")
if (!(entity =~ /private\s+Integer\s+quantidade_estoque\s*;/).find()) fail("the entity lost the attribute 'quantidade_estoque:Integer'")
if (!(entity =~ /private\s+Status\s+status\s*;/).find()) fail("the entity lost the enum attribute 'status:Status'")
if (!(entity =~ /private\s+String\s+etiquetas\s*;/).find()) fail("'etiquetas' did not fall back to String")
if (!(entity =~ /private\s+String\s+variacoes\s*;/).find()) fail("'variacoes' did not fall back to String")
if (entity.contains("java.util.List") || entity.contains("java.util.Map")) {
    fail("cenario C must not invent List/Map attributes")
}
if (entity =~ /@Transient/) fail("cenario C must not generate @Transient fields")
if (entity.contains("nested.")) fail("cenario C must not reference a nested type")

// ---------------------------------------------------------------------------
// 2) The top-level enum lives in the entity package
// ---------------------------------------------------------------------------
def statusFile = new File(projectRoot, "src/main/java/${packagePath}/Status.java")
if (!statusFile.isFile()) fail("top-level enum not found: ${statusFile.path}")
def status = statusFile.getText("UTF-8")
if (!status.contains("package it.pkg.produto;")) fail("Status does not declare the entity package")
if (!status.contains("public enum Status")) fail("Status is not a public enum")
['ATIVO', 'CANCELADO'].each { String constant ->
    if (!status.contains(constant)) fail("Status lost the constant '${constant}'")
}

// ---------------------------------------------------------------------------
// 3) No nested package for the fallback arrays
// ---------------------------------------------------------------------------
def nestedDir = new File(projectRoot, "src/main/java/${packagePath}/nested")
if (nestedDir.exists()) fail("cenario C must not generate the nested/ package")

return null
