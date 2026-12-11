/**
 * Contract test for the moduleType flag and the root template.
 *
 * Covers the catalog fragment, the built catalog, the pom marker and the
 * base-package scan of the generated root module.
 */
def fragment = new File("src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-37-module_type.xml")
def metadata = new File("target/classes/META-INF/maven/archetype-metadata.xml")
def pom = new File("src/main/resources/archetype-resources/pom.xml")
def apiStarter = new File("src/main/resources/archetype-resources/src/main/java/__entity_package_name__/ApiStarter.java")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

check("1.0 the moduleType fragment exists", fragment.isFile())
if (!fragment.isFile()) {
    println ""
    println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
    if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
    return
}

String fragmentText = fragment.getText("UTF-8")
def values = [
        "domain-root", "domain-child",
        "maven-root", "maven-child",
        "microservice-root", "microservice-child"
]
String regex = '^(domain-root|domain-child|maven-root|maven-child|microservice-root|microservice-child)$'

check("1.1 the fragment declares key=moduleType and default=domain-root",
        fragmentText.contains('key="moduleType"') &&
                fragmentText.contains("<defaultValue>domain-root</defaultValue>"))
check("1.2 the fragment carries the six values: ${values}",
        values.every { fragmentText.contains(it) })
check("1.3 the fragment carries the full validation regex",
        fragmentText.contains(regex))

String builtText = metadata.isFile() ? metadata.getText("UTF-8") : ""
check("2.1 the built catalog declares moduleType with default=domain-root",
        metadata.isFile() &&
                builtText.contains('<requiredProperty key="moduleType">') &&
                (builtText =~ /(?s)<requiredProperty key="moduleType">\s*<defaultValue>domain-root<\/defaultValue>/).find())
check("2.2 the built catalog carries the moduleType regex",
        builtText.contains(regex))

String pomText = pom.isFile() ? pom.getText("UTF-8") : ""
check("3.1 the pom template publishes the edaModuleType marker",
        pom.isFile() && pomText.contains('<edaModuleType>${moduleType}</edaModuleType>'))

String apiText = apiStarter.isFile() ? apiStarter.getText("UTF-8") : ""
check("3.2 the ApiStarter template scans the base package",
        apiStarter.isFile() && apiText.contains('@SpringBootApplication(scanBasePackages = "${package}")'))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")