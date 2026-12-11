/**
 * Dispatch of the moduleType in the COMPOSED post-processor.
 *
 * Covers the default (absent -> domain-root), the four reserved types
 * (MOD-10), an unknown value (MOD-11), the domain-child branch and the
 * report order (handler first, footer prints afterwards).
 */
def h = new GroovyClassLoader(this.class.classLoader)
        .parseClass(new File("src/test/archetype-post-generate/PostProcessorHarness.groovy")).newInstance()

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

def composed = new File("target/classes/META-INF/archetype-post-generate.groovy")
check("1.1 the composed post-processor exists (process-resources ran)", composed.isFile())

def baseFlags = [
        enable_binding_external_properties: "false",
        enable_binding_external_properties_tests: "false",
        enable_default_binding_external_properties: "false",
        enable_list_binding_external_properties: "false",
        enable_map_binding_external_properties: "false",
        enable_binding_external_properties_validation: "false",
        binding_external_properties_mutability: "none",
        enable_docker_support: "false",
        enable_custom_entity_attributes: "false",
        custom_entity_attributes_list: "false",
        custom_entity_attribute_imports: "none",
        contract_enum_definitions: "none",
        contract_nested_type_definitions: "none",
        entity_contract_file_path: "none",
        enable_git_support: "false",
        enable_lombok_support: "false",
        extra_pom_dependencies: "false",
        config_file_format: "1",
        show_archetype_post_generate_log: "true",
        enable_folder_src_test_java: "true"
]

def run = { Map<String, String> extra ->
    File root = File.createTempDir("module-dispatch-", "")
    root.deleteOnExit()
    Map<String, String> flags = new LinkedHashMap<String, String>(baseFlags)
    flags.putAll(extra)
    return h.runFull(root, flags)
}
def errorOf = { Map<String, String> extra ->
    try {
        run(extra)
        return null
    } catch (Throwable t) {
        return (t.message == null) ? t.getClass().name : t.message
    }
}

// ---------------------------------------------------------------------------
// Default and explicit root
// ---------------------------------------------------------------------------
def defaultOut = run([:])
check("2.1 an absent moduleType falls back to domain-root",
        defaultOut.contains("MODULE_REPORT: moduleType=domain-root"))

def explicitRoot = run([moduleType: "domain-root"])
check("2.2 an explicit domain-root runs the root handler",
        explicitRoot.contains("MODULE_REPORT: moduleType=domain-root"))

// ---------------------------------------------------------------------------
// The four reserved types -> MOD-10
// ---------------------------------------------------------------------------
["maven-root", "maven-child", "microservice-root", "microservice-child"].eachWithIndex { value, index ->
    String error = errorOf([moduleType: value])
    check("3.${index + 1} ${value} aborts with ERRO [${value}] MOD-10",
            error != null && error.contains("ERRO [" + value + "] MOD-10"))
}

// ---------------------------------------------------------------------------
// Unknown value -> MOD-11 with the allowed values
// ---------------------------------------------------------------------------
String unknown = errorOf([moduleType: "domain-ish"])
check("4.1 an unknown value aborts with MOD-11",
        unknown != null && unknown.contains("MOD-11") && unknown.contains("ERRO [domain-ish"))
check("4.2 the MOD-11 message lists the six allowed values",
        unknown != null && ["domain-root", "domain-child", "maven-root", "maven-child",
                            "microservice-root", "microservice-child"].every { unknown.contains(it) })

// ---------------------------------------------------------------------------
// domain-child: stub of the phase (aborts with MOD-10 until the child flow)
// ---------------------------------------------------------------------------
String childStub = errorOf([moduleType: "domain-child"])
check("5.1 the domain-child branch reaches the child handler",
        childStub != null && childStub.contains("MOD-01"))

// ---------------------------------------------------------------------------
// Report order: dispatch -> root/child handlers -> footer
// ---------------------------------------------------------------------------
if (composed.isFile()) {
    String source = composed.getText("UTF-8")
    int dispatch = source.indexOf("// BODY-17-MODULE-DISPATCH.GROOVY")
    int rootHandler = source.indexOf("// BODY-18-MODULE-ROOT-HANDLER.GROOVY")
    int childHandler = source.indexOf("// BODY-19-MODULE-RESERVED-HANDLERS.GROOVY")
    int footer = source.indexOf("// BODY-11-FOOTER.GROOVY")
    check("6.1 the dispatch runs before the handlers",
            dispatch >= 0 && rootHandler > dispatch && childHandler > rootHandler)
    check("6.2 the footer (report) runs after the handlers",
            footer > childHandler)
    check("6.3 the composed artifact declares the abort table",
            source.contains("// SNIPPET-21-MODULE-ABORT.GROOVY") && source.contains("def abortModule("))
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")