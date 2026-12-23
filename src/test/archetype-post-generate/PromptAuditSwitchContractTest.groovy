import java.util.Arrays
import java.util.zip.ZipFile

def instruction = new File("src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md")
def catalog = new File("target/classes/META-INF/maven/archetype-metadata.xml")
def runner = new File("src/test/groovy/run-archetype-post-generate-tests.groovy")
def suitesDir = new File("src/test/archetype-post-generate")
def readme = new File("README.md")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

def instructionText = instruction.isFile() ? instruction.getText("UTF-8") : ""
def catalogText = catalog.isFile() ? catalog.getText("UTF-8") : ""
def flagKeys = []
(catalogText =~ /<requiredProperty\s+key="([^"]+)"/).each { flagKeys << it[1] }
def auditSwitch = "relatorio_auditoria_da_trilha_dos_prompts_de_inferencia"

check("1.1 the catalog exists with 29 flags", catalog.isFile() && flagKeys.size() == 29)
check("1.2 show_archetype_post_generate_log is an existing catalog flag",
        flagKeys.contains("show_archetype_post_generate_log"))
check("1.3 the audit switch is not a catalog flag", !flagKeys.contains(auditSwitch))

check("2.1 the instruction names the existing post-processing log flag",
        instructionText.contains("show_archetype_post_generate_log"))
check("2.2 the instruction enables the existing flag automatically when the switch is on",
        instructionText.contains("-Dshow_archetype_post_generate_log=true") &&
                instructionText.contains(auditSwitch) &&
                instructionText.contains("sem criar flag nova"))
check("2.3 the instruction keeps the existing flag false when the switch is off",
        instructionText.contains("padrão `false`") && instructionText.contains("desligado"))
check("2.4 the instruction records processing with the complete command and exit code",
        instructionText.contains("processing|command=") && instructionText.contains("exit=") &&
                instructionText.contains("comando Maven completo"))
check("2.5 the instruction records the post-processing log as post|log=",
        instructionText.contains("post|log=") && instructionText.toLowerCase().contains("pós-processamento"))
check("2.6 the instruction masks flag values in the displayed processing command",
        instructionText.contains("-Dnome=***"))

def newSuites = [
        "PromptAuditStamperContractTest.groovy",
        "PromptAuditVerifierTest.groovy",
        "PromptAuditProcedureContractTest.groovy",
        "PromptAuditSwitchContractTest.groovy"
]
def runnerText = runner.isFile() ? runner.getText("UTF-8") : ""
check("3.1 the four new audit suites exist",
        newSuites.every { new File(suitesDir, it).isFile() })
check("3.2 the runner registers the four new audit suites",
        newSuites.every { runnerText.contains(it) })

def readmeText = readme.isFile() ? readme.getText("UTF-8") : ""
check("4.1 the README documents the operator initial prompt with the audit switch and default off",
        readmeText.contains(auditSwitch) &&
                !readmeText.contains("relatorio_etapas") &&
                readmeText.toLowerCase().contains("prompt inicial") &&
                readmeText.toLowerCase().contains("desligado"))
check("4.2 the instruction declares OpenCode, Spec Kit and instruction+script without harness log dependency",
        instructionText.contains("OpenCode") && instructionText.contains("Spec Kit") &&
                instructionText.contains("instrução e script") &&
                instructionText.contains("sem depender de log de ferramenta do harness"))
def forbiddenInstructionTerms = ["tool_use", "transcript", "session_id", ".opencode", ".claude", "password", "secret", "api_key"]
check("4.3 the instruction has no harness internal tool name and no secret",
        forbiddenInstructionTerms.every { !instructionText.toLowerCase().contains(it) })

if (System.getProperty("eda.verify.installed.jar") == "true") {
    def jar = new File(System.getProperty("user.home"),
            ".m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/eda-archetype-0.0.1-SNAPSHOT.jar")
    check("5.1 the installed artifact exists", jar.isFile())
    if (jar.isFile()) {
        def zip = new ZipFile(jar)
        try {
            def entryNames = []
            def enumeration = zip.entries()
            while (enumeration.hasMoreElements()) {
                entryNames << enumeration.nextElement().name
            }
            def procedureEntries = entryNames.findAll { it ==~ /^llm-maven-flags-inference\/.+\.(md|json)$/ }
            def mdEntries = procedureEntries.findAll { it.endsWith(".md") }
            def jsonEntries = procedureEntries.findAll { it.endsWith(".json") }
            check("5.2 the installed JAR carries 54 procedure files (48 Markdown and 6 JSON)",
                    procedureEntries.size() == 54 && mdEntries.size() == 48 && jsonEntries.size() == 6)
            def unsealed = []
            mdEntries.each { String name ->
                def text = zip.getInputStream(zip.getEntry(name)).getText("UTF-8")
                def lines = text.readLines()
                if (lines.isEmpty() || !(lines.last() ==~ /^<!-- EDA-PROMPT-SEAL: [0-9a-f]{8} -->$/)) {
                    unsealed << name
                }
            }
            check("5.3 the installed JAR carries the 48 sealed Markdown files: ${unsealed.size()}", unsealed.isEmpty())
            def jsonDiffs = jsonEntries.findAll { String name ->
                def source = new File("src/main/resources/llm-maven-flags-inference",
                        name.substring("llm-maven-flags-inference/".length()))
                !source.isFile() || !Arrays.equals(source.bytes, zip.getInputStream(zip.getEntry(name)).bytes)
            }
            check("5.4 the installed JAR carries the 6 JSON identical to source", jsonDiffs.isEmpty())
            def manifestEntry = zip.getEntry("META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv")
            check("5.5 the installed JAR carries the manifest outside llm-maven-flags-inference/",
                    manifestEntry != null &&
                            !entryNames.any { it.startsWith("llm-maven-flags-inference/") && it.endsWith("prompt-audit-manifest.tsv") })
        } finally {
            zip.close()
        }
    }
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
