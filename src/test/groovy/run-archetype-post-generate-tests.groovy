/**
 * Unit-test runner for the ARCHETYPE POST-PROCESSOR.
 *
 * Runs the post-processor suites only.
 *
 * Why this exists: the suites are plain Groovy scripts (no JUnit infra in this
 * repo), so surefire never picked them up. This runner evaluates each suite
 * in-process; a failing suite throws (instead of calling System.exit), which
 * the runner catches and turns into a build failure.
 *
 * Wired into the build by the `groovy-maven-plugin` execution
 * `archetype-post-generate-test-runner` (phase: test).
 */

List<String> suites = [
        // composer / build / metadata
        "src/test/archetype-post-generate/ComposerTest.groovy",
        "src/test/archetype-post-generate/BuildArtifactsTest.groovy",
        "src/test/archetype-post-generate/MetadataContractTest.groovy",
        "src/test/archetype-post-generate/ModuleTypeCatalogTest.groovy",
        "src/test/archetype-post-generate/FilesetConsistencyTest.groovy",
        "src/test/archetype-post-generate/TemplateFlagConsistencyTest.groovy",
        "src/test/archetype-post-generate/ConfigImportConsistencyTest.groovy",
        // templates
        "src/test/archetype-post-generate/TemplateResourceContractTest.groovy",
        "src/test/archetype-post-generate/TemplateGuardSemanticsTest.groovy",
        "src/test/archetype-post-generate/EntityContractLombokParityTest.groovy",
        "src/test/archetype-post-generate/ContractSchemaTestGeneratorTest.groovy",
        "src/test/archetype-post-generate/ContractTestLayoutTest.groovy",
        // packaged procedure
        "src/test/archetype-post-generate/ProcedureContractTest.groovy",
        "src/test/archetype-post-generate/DestinationContractTest.groovy",
        "src/test/archetype-post-generate/PathRenameContractTest.groovy",
        "src/test/archetype-post-generate/HardStopContractTest.groovy",
        "src/test/archetype-post-generate/CatalogSyncContractTest.groovy",
        "src/test/archetype-post-generate/FileRenameContractTest.groovy",
        "src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy",
        "src/test/archetype-post-generate/PromptAuditStamperContractTest.groovy",
        "src/test/archetype-post-generate/PromptAuditVerifierTest.groovy",
        "src/test/archetype-post-generate/PromptAuditProcedureContractTest.groovy",
        "src/test/archetype-post-generate/PromptAuditSwitchContractTest.groovy",
        "src/test/archetype-post-generate/ReportDisplaySwitchContractTest.groovy",
        "src/test/archetype-post-generate/ReportSwitchNamingContractTest.groovy",
        "src/test/archetype-post-generate/ReportSwitchActivationMatrixContractTest.groovy",
        "src/test/archetype-post-generate/ReportSwitchReadmeDocumentationContractTest.groovy",
        "src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy",
        "src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy",
        "src/test/archetype-post-generate/SpecFlagOptionsContractTest.groovy",
        "src/test/archetype-post-generate/FlagOptionResolutionContractTest.groovy",
        // catalog fragments
        "src/test/archetype-post-generate/CatalogFragmentContractTest.groovy",
        // absent / malformed flag values
        "src/test/archetype-post-generate/SnippetAbsentPropertyTest.groovy",
        "src/test/archetype-post-generate/SnippetMalformedValueTest.groovy",
        // composer failure paths + production pipeline
        "src/test/archetype-post-generate/ComposerFailurePathTest.groovy",
        "src/test/archetype-post-generate/PostProcessorPipelineTest.groovy",
        "src/test/archetype-post-generate/ModuleTypeDispatchTest.groovy",
        "src/test/archetype-post-generate/DomainChildFlowTest.groovy",
        "src/test/archetype-post-generate/DomainChildContractTest.groovy",
        // documentation
        "src/test/archetype-post-generate/PromptTypeContractTest.groovy",
        "src/test/archetype-post-generate/ReadmeConsistencyTest.groovy",
        // variables
        "src/test/archetype-post-generate/VariablesTest.groovy",
        "src/test/archetype-post-generate/VariablesCustomTypesTest.groovy",
        // body
        "src/test/archetype-post-generate/BodyFunctionsTest.groovy",
        "src/test/archetype-post-generate/BodyVariablesTest.groovy",
        // snippets
        "src/test/archetype-post-generate/SnippetBindingExternalPropertiesTest.groovy",
        "src/test/archetype-post-generate/SnippetBindingExternalPropertiesTestTest.groovy",
        "src/test/archetype-post-generate/SnippetContractEnumsTest.groovy",
        "src/test/archetype-post-generate/SnippetContractNestedTypesTest.groovy",
        "src/test/archetype-post-generate/SnippetEntityContractTest.groovy",
        "src/test/archetype-post-generate/SnippetContractSchemaTestTest.groovy",
        "src/test/archetype-post-generate/SnippetExtraPomDependenciesTest.groovy",
        "src/test/archetype-post-generate/SnippetGithubTest.groovy",
        "src/test/archetype-post-generate/SnippetPropertiesFiletypeTest.groovy",
        "src/test/archetype-post-generate/SnippetSrcTestJavaTest.groovy",
        // coverage
        "src/test/archetype-post-generate/CoverageRegistryTest.groovy",
        // integration fixtures
        "src/test/archetype-post-generate/FixturesMatrixTest.groovy"
]

int failed = 0
int executed = 0

suites.each { String suitePath ->
    File suiteFile = new File(suitePath)
    if (!suiteFile.isFile()) {
        failed++
        println "[archetype-post-generate] MISSING SUITE: ${suitePath}"
        return
    }
    println ""
    println "[archetype-post-generate] ===== ${suiteFile.name} ====="
    try {
        new GroovyShell(this.class.classLoader).evaluate(suiteFile)
        executed++
        println "[archetype-post-generate] PASSED: ${suiteFile.name}"
    } catch (Throwable t) {
        failed++
        println "[archetype-post-generate] FAILED: ${suiteFile.name}"
        println "[archetype-post-generate]   ${t.message}"
    }
}

println ""
println "[archetype-post-generate] ${executed}/${suites.size()} suite(s) passed, ${failed} failed"
if (failed > 0) {
    throw new RuntimeException("Archetype post-generate unit test failure: ${failed} suite(s) did not pass")
}
