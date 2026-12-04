// -----------------------------------------------------------------------------

// SNIPPET-20-CONTRACT_SCHEMA_TEST.GROOVY -------------------------------------
// OWNER: the contract schema test package of the GENERATED application.
//
// Keeps <srcTestJava>/<pacote base>/<entity_package_name>/contract when the
// per-feature contract was persisted by generator-03; otherwise removes the
// package, so no generated schema test points to a missing contract.
//
// No user-facing flag: the presence of the persisted contract IS the trigger
// (generator-03 runs before this snippet because GENERATORS precede SNIPPETS).

def contractSchemaTestPersisted =
        resolveContractFolder(srcTestResources, "${properties?.package}".trim(), entity_folder)
                .resolve("contract.json").toFile().isFile()

Path contractSchemaTestFolder =
        resolveContractFolder(srcTestJava, "${properties?.package}".trim(), entity_folder)

if (contractSchemaTestPersisted) {
    log_text += "\nCONTRACT_SCHEMA_TEST: kept " + contractSchemaTestFolder + "\n"
    println "Contract schema test kept: " + contractSchemaTestFolder
} else {
    deleteFolder(contractSchemaTestFolder.toFile())
    log_text += "\nCONTRACT_SCHEMA_TEST: removed " + contractSchemaTestFolder + " (no persisted contract)\n"
    println "Contract schema test removed (no persisted contract): " + contractSchemaTestFolder
}
