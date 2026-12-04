/**
 * Unit test for the post-processor PATH/GLOBAL variables (body).
 * Asserts the path tree derived from request.outputDirectory/artifactId.
 */
import java.nio.file.Path

def body = new File("src/main/resources/META-INF/archetype_post_generate_body")
def files = ["body-03-logging-variables.groovy", "body-04-global-variables.groovy", "body-05-path-root-variables.groovy",
             "body-06-path-src-main-variables.groovy", "body-07-path-src-test-variables.groovy",
             "body-08-path-logback-variables.groovy", "body-09-path-security-variables.groovy",
             "body-14-java-source-functions.groovy"]
def source = "import java.nio.file.Path\n" + files.collect { new File(body, it).getText("UTF-8") }.join("\n")

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

def root = File.createTempDir("body-vars-", ""); root.deleteOnExit()
def properties = new Properties()
properties.put("package", "it.pkg")
properties.put("entity_name", "MyEntity")
properties.put("entity_package_name", "myentity")

def binding = new Binding()
binding.setVariable("request", [outputDirectory: root.parentFile.absolutePath, artifactId: root.name])
binding.setVariable("properties", properties)
def names = ["projectRootFolder", "srcMainJava", "srcMainJavaBaseFolder", "srcMainJavaConfigFolder",
             "srcMainJavaEntityFolder", "srcMainJavaConfigPropertiesFolder",
             "srcMainJavaConfigPropertiesListFolder", "srcMainJavaConfigPropertiesMapFolder",
             "srcMainResources", "srcMainResourcesProperties", "srcTestJava", "srcTestResources",
             "srcTestJavaConfigPropertiesFolder", "srcTestJavaConfigPropertiesListFolder",
             "srcTestJavaConfigPropertiesMapFolder", "filePathAppKey", "filePathAppPub",
             "folderJwtPath", "logbackAppenderSmtpPathFile", "logbackAppenderRolFilePathFile",
             "rootGitIgnoreFile", "rootGitFolder", "rootDockerFolder", "rootELKFolder", "log_text"]
def capture = "def contractFolder = resolveContractFolder(srcTestResources, 'it.pkg', 'myentity')\n" +
        "def contractFile = contractFolder.resolve('contract.json')\n" +
        "captured = [" + names.collect { "${it}: ${it}" }.join(", ") +
        ", contractFolder: contractFolder, contractFile: contractFile]"
new GroovyShell(binding).evaluate(source + "\n" + capture)
def p = (Map) binding.getVariable("captured")

def eq = { String name, String expected -> p[name]?.toString()?.replace('\\', '/') == expected.replace('\\', '/') }

check("1.1 projectRootFolder points to the generated project", eq("projectRootFolder", root.absolutePath))
check("1.2 srcMainJava", eq("srcMainJava", "${root.absolutePath}/src/main/java"))
check("1.3 srcMainJavaBaseFolder", eq("srcMainJavaBaseFolder", "${root.absolutePath}/src/main/java/it/pkg"))
check("1.4 srcMainJavaConfigFolder", eq("srcMainJavaConfigFolder", "${root.absolutePath}/src/main/java/it/pkg/config"))
check("1.5 srcMainJavaEntityFolder", eq("srcMainJavaEntityFolder", "${root.absolutePath}/src/main/java/it/pkg/myentity"))
check("1.6 srcMainJavaConfigPropertiesFolder", eq("srcMainJavaConfigPropertiesFolder", "${root.absolutePath}/src/main/java/it/pkg/config/properties"))
check("1.7 srcMainJavaConfigPropertiesListFolder", eq("srcMainJavaConfigPropertiesListFolder", "${root.absolutePath}/src/main/java/it/pkg/config/properties/list_properties"))
check("1.8 srcMainJavaConfigPropertiesMapFolder", eq("srcMainJavaConfigPropertiesMapFolder", "${root.absolutePath}/src/main/java/it/pkg/config/properties/map_properties"))
check("1.9 srcMainResources", eq("srcMainResources", "${root.absolutePath}/src/main/resources"))
check("1.10 srcMainResourcesProperties", eq("srcMainResourcesProperties", "${root.absolutePath}/src/main/resources/properties"))
check("1.11 srcTestJava", eq("srcTestJava", "${root.absolutePath}/src/test/java"))
check("1.12 srcTestResources", eq("srcTestResources", "${root.absolutePath}/src/test/resources"))
check("1.13 srcTestJavaConfigPropertiesFolder", eq("srcTestJavaConfigPropertiesFolder", "${root.absolutePath}/src/test/java/it/pkg/config/properties"))
check("1.14 srcTestJavaConfigPropertiesListFolder", eq("srcTestJavaConfigPropertiesListFolder", "${root.absolutePath}/src/test/java/it/pkg/config/properties/list_properties"))
check("1.15 srcTestJavaConfigPropertiesMapFolder", eq("srcTestJavaConfigPropertiesMapFolder", "${root.absolutePath}/src/test/java/it/pkg/config/properties/map_properties"))
check("1.16 the JWT key path lives under security/", eq("filePathAppKey", "${root.absolutePath}/src/main/resources/security/appJwt.key"))
check("1.17 the JWT pub path lives under security/", eq("filePathAppPub", "${root.absolutePath}/src/main/resources/security/appJwt.pub"))
check("1.18 folderJwtPath lives in the shared core", eq("folderJwtPath", "${root.absolutePath}/src/main/java/it/pkg/config/authentication"))
check("1.19 logback smtp appender path", eq("logbackAppenderSmtpPathFile", "${root.absolutePath}/src/main/resources/logback-spring-config/appender-smtp-email.xml"))
check("1.20 logback rolling-file appender path", eq("logbackAppenderRolFilePathFile", "${root.absolutePath}/src/main/resources/logback-spring-config/appender-rolfile-file.xml"))
check("1.21 rootGitIgnoreFile points to the generated 'gitignore'", eq("rootGitIgnoreFile", "${root.absolutePath}/gitignore"))
check("1.22 rootGitFolder", eq("rootGitFolder", "${root.absolutePath}/git_temp"))
check("1.23 rootDockerFolder", eq("rootDockerFolder", "${root.absolutePath}/docker"))
check("1.24 rootELKFolder", eq("rootELKFolder", "${root.absolutePath}/ELK"))
check("1.25 the log buffer starts with the post-processor header",
        p["log_text"]?.toString()?.contains("ARCHETYPE-POST-GENERATE LOG:  STARTING"))
check("1.26 resolveContractFolder derives the per-feature contract folder",
        eq("contractFolder", "${root.absolutePath}/src/test/resources/it/pkg/myentity/contract"))
check("1.27 resolveContractFolder derives the per-feature contract file",
        eq("contractFile", "${root.absolutePath}/src/test/resources/it/pkg/myentity/contract/contract.json"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
