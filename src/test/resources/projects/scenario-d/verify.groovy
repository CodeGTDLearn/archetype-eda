/**
 * verify.groovy - cenario D do README (secao 7.4).
 *
 * Espelho automatizado: cadeia de objetos aninhados de tres niveis
 * (DadosEntrega -> Transportadora -> ContatoOperacional), sem enum.
 */
def _basedir = null
try { _basedir = basedir } catch (Throwable t) { _basedir = null }
if (_basedir == null) _basedir = System.getProperty('basedir')
if (_basedir == null) throw new IllegalStateException("verify.groovy: basedir not bound")

def expectedArtifactId = 'scenario-d'
def packagePath = 'it/pkg/produto'
def nestedPath = "${packagePath}/nested"
def basedirFile = new File(_basedir as String)
def projectRoot = new File(basedirFile, "project/${expectedArtifactId}")
if (!projectRoot.exists()) projectRoot = basedirFile

def fail = { String message -> throw new IllegalStateException("verify.groovy: " + message) }

// ---------------------------------------------------------------------------
// 1) The entity references the deepest POJO by FQN and marks it @Transient
// ---------------------------------------------------------------------------
def entityFile = new File(projectRoot, "src/main/java/${packagePath}/Produto.java")
if (!entityFile.isFile()) fail("generated entity not found: ${entityFile.path}")
def entity = entityFile.getText("UTF-8")

if (!(entity =~ /(?s)@Transient\s+private\s+it\.pkg\.produto\.nested\.DadosEntrega\s+dadosEntrega\s*;/).find()) {
    fail("the entity does not mark 'dadosEntrega' @Transient with the FQN")
}
if (!entity.contains("import jakarta.persistence.Transient;")) fail("the entity does not import jakarta.persistence.Transient")
if (entity.contains("import it.pkg.produto.nested.")) fail("the entity must NOT import a nested type (it uses the FQN)")
if (!(entity =~ /private\s+String\s+nome_produto\s*;/).find()) fail("the entity lost the regular attribute 'nome_produto'")

// ---------------------------------------------------------------------------
// 2) The three POJOs exist in the 'nested' subpackage, each level intact
// ---------------------------------------------------------------------------
def dadosFile = new File(projectRoot, "src/main/java/${nestedPath}/DadosEntrega.java")
def transportadoraFile = new File(projectRoot, "src/main/java/${nestedPath}/Transportadora.java")
def contatoFile = new File(projectRoot, "src/main/java/${nestedPath}/ContatoOperacional.java")
[dadosFile, transportadoraFile, contatoFile].each { File f ->
    if (!f.isFile()) fail("nested POJO not found: ${f.path}")
}

def dados = dadosFile.getText("UTF-8")
if (!dados.contains("package it.pkg.produto.nested;")) fail("DadosEntrega does not declare the nested package")
if (!(dados =~ /private\s+String\s+rua\s*;/).find()) fail("DadosEntrega lost 'rua'")
if (!(dados =~ /private\s+Integer\s+numero\s*;/).find()) fail("DadosEntrega lost 'numero'")
if (!(dados =~ /private\s+Transportadora\s+transportadora\s*;/).find()) fail("DadosEntrega does not reference 'transportadora'")

def transportadora = transportadoraFile.getText("UTF-8")
if (!transportadora.contains("package it.pkg.produto.nested;")) fail("Transportadora does not declare the nested package")
if (!(transportadora =~ /private\s+String\s+nomeFantasia\s*;/).find()) fail("Transportadora lost 'nomeFantasia'")
if (!(transportadora =~ /private\s+ContatoOperacional\s+contatoOperacional\s*;/).find()) fail("Transportadora does not reference 'contatoOperacional'")

def contato = contatoFile.getText("UTF-8")
if (!contato.contains("package it.pkg.produto.nested;")) fail("ContatoOperacional does not declare the nested package")
if (!(contato =~ /private\s+String\s+nomeResponsavel\s*;/).find()) fail("ContatoOperacional lost 'nomeResponsavel'")
if (!(contato =~ /private\s+String\s+telefone\s*;/).find()) fail("ContatoOperacional lost 'telefone'")
if (!(contato =~ /private\s+String\s+email\s*;/).find()) fail("ContatoOperacional lost 'email'")

// ---------------------------------------------------------------------------
// 3) No enum exists for a contract without UPPERCASE arrays
// ---------------------------------------------------------------------------
def statusFile = new File(projectRoot, "src/main/java/${packagePath}/Status.java")
if (statusFile.exists()) fail("cenario D must not generate a top-level enum")
def enumFiles = []
new File(projectRoot, "src/main/java/${nestedPath}").eachFileRecurse { File f ->
    if (f.isFile() && f.name.endsWith(".java") && f.getText("UTF-8").contains("public enum")) {
        enumFiles << f.name
    }
}
if (!enumFiles.isEmpty()) fail("cenario D must not generate nested enums: ${enumFiles}")

return null
