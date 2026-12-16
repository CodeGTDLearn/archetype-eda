/**
 * Unit test for the post-processor PATH/GLOBAL variables (body).
 * Asserts the path tree derived from request.outputDirectory/artifactId.
 */
import java.nio.file.Path

def body = new File("src/main/resources/META-INF/archetype_post_generate_body")
def files = ["body-03-logging-variables.groovy", "body-04-global-variables.groovy", "body-05-path-root-variables.groovy",
             "body-06-path-src-main-variables.groovy", "body-07-path-src-test-variables.groovy",
             "body-08-module-type-variables.groovy", "body-09-module-child-paths.groovy",
             "body-15-module-child-inclusions.groovy", "body-16-module-sandbox-variables.groovy"]
def source = files.collect { new File(body, it).getText("UTF-8") }.join("\n")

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
def names = ["projectRootFolder", "srcMainJava", "srcMainJavaEntityFolder", "srcMainResources",
             "srcMainResourcesProperties", "srcTestJava", "srcTestResources",
             "srcTestJavaEntityConfigPropertiesFolder",
             "rootGitIgnoreFile", "rootGitFolder", "log_text",
             "module_type_values", "module_type_reserved", "module_child_is_enabled",
             "module_child_inclusions", "module_child_exclusions", "module_sandbox_name",
             "module_sandbox_temp_root", "module_child_parent_root"]
def capture = "captured = [" + names.collect { "${it}: ${it}" }.join(", ") + "]"
new GroovyShell(binding).evaluate(source + "\n" + capture)
def p = (Map) binding.getVariable("captured")

def eq = { String name, String expected -> p[name]?.toString()?.replace('\\', '/') == expected.replace('\\', '/') }

check("1.1 projectRootFolder points to the generated project", eq("projectRootFolder", root.absolutePath))
check("1.2 srcMainJava", eq("srcMainJava", "${root.absolutePath}/src/main/java"))
check("1.3 srcMainJavaEntityFolder", eq("srcMainJavaEntityFolder", "${root.absolutePath}/src/main/java/it/pkg/myentity"))
check("1.4 srcMainResources", eq("srcMainResources", "${root.absolutePath}/src/main/resources"))
check("1.5 srcMainResourcesProperties", eq("srcMainResourcesProperties", "${root.absolutePath}/src/main/resources/properties"))
check("1.6 srcTestJava", eq("srcTestJava", "${root.absolutePath}/src/test/java"))
check("1.7 srcTestResources", eq("srcTestResources", "${root.absolutePath}/src/test/resources"))
check("1.8 srcTestJavaEntityConfigPropertiesFolder",
        eq("srcTestJavaEntityConfigPropertiesFolder", "${root.absolutePath}/src/test/java/myentity/config/properties"))
check("1.9 rootGitIgnoreFile points to the generated 'gitignore'", eq("rootGitIgnoreFile", "${root.absolutePath}/gitignore"))
check("1.10 rootGitFolder", eq("rootGitFolder", "${root.absolutePath}/git_temp"))
check("1.12 the log buffer starts with the post-processor header",
        p["log_text"]?.toString()?.contains("ARCHETYPE-POST-GENERATE LOG:  STARTING"))

check("1.13 the moduleType vocabulary carries the six allowed values",
        (p["module_type_values"] as List)?.size() == 6 &&
                (p["module_type_values"] as List)?.contains("domain-root") &&
                (p["module_type_values"] as List)?.contains("microservice-child"))
check("1.14 the four reserved values are listed",
        (p["module_type_reserved"] as List)?.size() == 4 &&
                (p["module_type_reserved"] as List)?.contains("maven-root"))
check("1.15 the child path discovery stays off for domain-root",
        p["module_child_is_enabled"] == false && p["module_child_parent_root"] == null)
def expectedExclusions = [
        'pom.xml',
        '**/ApiStarter.java',
        'src/test/resources/application.properties',
        'src/test/resources/application.yml',
        'src/test/resources/application.yaml',
        'src/test/resources/banner.txt',
        'src/test/resources/logback.xml',
        'src/test/resources/logback-spring.xml',
        'src/test/resources/contracts/**'
]
check("1.16 the selective copy carries four inclusions and nine exclusions",
        (p["module_child_inclusions"] as List)?.size() == 4 &&
                (p["module_child_exclusions"] as List) == expectedExclusions)
check("1.17 the sandbox is the generated module root",
        p["module_sandbox_name"]?.toString() == root.name)
check("1.18 the sandbox temp root is inside java.io.tmpdir and canonical",
        p["module_sandbox_temp_root"] != null &&
                (p["module_sandbox_temp_root"] as Path).toFile().getCanonicalFile().toPath() ==
                        (p["module_sandbox_temp_root"] as Path))

// 1.19: a NON-CANONICAL java.io.tmpdir (junction alias) must still come out canonical.
File alias = new File(root.parentFile, "body-vars-alias-" + System.nanoTime())
boolean isWindowsHost = System.getProperty("os.name", "").toLowerCase().contains("windows")
Process mklink = null
String mklinkOutput = ""
if (isWindowsHost) {
    def mklinkBuilder = new ProcessBuilder("cmd", "/c", "mklink", "/J",
            '"' + alias.absolutePath + '"', '"' + root.parentFile.absolutePath + '"')
    mklinkBuilder.redirectErrorStream(true)
    mklink = mklinkBuilder.start()
    mklinkOutput = mklink.inputStream.getText("UTF-8").trim()
}
boolean aliasCreated = mklink != null && mklink.waitFor() == 0 && alias.isDirectory()
if (aliasCreated) {
    String savedTmp = System.getProperty("java.io.tmpdir")
    Path aliasTempRoot = null
    Path aliasCanonical = alias.getCanonicalFile().toPath()
    try {
        System.setProperty("java.io.tmpdir", alias.absolutePath)
        def aliasBinding = new Binding()
        aliasBinding.setVariable("request", [outputDirectory: alias.absolutePath, artifactId: "alias-probe"])
        aliasBinding.setVariable("properties", properties)
        new GroovyShell(aliasBinding).evaluate(source + "\n" + capture)
        aliasTempRoot = (Path) ((Map) aliasBinding.getVariable("captured"))["module_sandbox_temp_root"]
    } finally {
        System.setProperty("java.io.tmpdir", savedTmp)
        def rmdir = new ProcessBuilder("cmd", "/c", "rmdir", '"' + alias.absolutePath + '"').start()
        rmdir.inputStream.getText("UTF-8")
        rmdir.waitFor()
    }
    check("1.19 a non-canonical java.io.tmpdir is canonicalised",
            aliasTempRoot != null &&
                    aliasTempRoot == aliasCanonical)
} else if (isWindowsHost) {
    println "FAIL: 1.19 junction unavailable - mklink exit ${mklink.exitValue()} output: ${mklinkOutput}"
    check("1.19 a non-canonical java.io.tmpdir is canonicalised", false)
} else {
    println "SKIP (non-Windows): 1.19 junction is a Windows feature"
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
