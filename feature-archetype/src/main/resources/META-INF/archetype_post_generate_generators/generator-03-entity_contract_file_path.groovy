// -----------------------------------------------------------------------------

// GENERATOR-03-ENTITY_CONTRACT_FILE_PATH.GROOVY -------------------------------
// FR-023 (contract persistence): copies the contract of the functionality into
// its own package:
//
//     src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json
//
// The partial always computes the test paths: the test tree belongs to the
// target application, not to a choice of this generation.
//
// The source comes from entity_contract_file_path. "none" (or blank/absent)
// means the functionality was added without a contract. An existing contract
// is NEVER overwritten, so the contract of a previous functionality stays
// intact.

def entityContractFlag = (entity_contract_file_path == null) ? "" : entity_contract_file_path.trim()
if (entityContractFlag.isEmpty() || entityContractFlag == 'none' || entityContractFlag == 'null') {
    log_text += "\nENTITY_CONTRACT: flag absent - the contract was NOT persisted\n"
    println "Entity contract not informed - nothing to persist."
} else {
    def entityContractSourceFile = resolveExistingFileWalkingUp(projectRootFolder, entityContractFlag, 12)

    if (entityContractSourceFile == null) {
        log_text += "\nENTITY_CONTRACT: source not found for '" + entityContractFlag +
                "' - the contract was NOT persisted\n"
        println "WARNING: entity_contract_file_path '" + entityContractFlag +
                "' does not exist - the contract was NOT persisted."
    } else {
        Path entityContractsFolder =
                resolveContractFolder(srcTestResources, "${properties?.package}".trim(), entity_folder)
        Path entityContractTarget = entityContractsFolder.resolve("contract.json")

        // T052: the resolved contract path is recorded ONCE, and only when the
        // partial log switch is on.
        if (partialPostGenerateLogEnabled()) {
            log_text += "\nCONTRACT_PATH: " + entityContractTarget + "\n"
            println "CONTRACT_PATH: " + entityContractTarget
        }

        if (entityContractTarget.toFile().exists()) {
            log_text += "\nENTITY_CONTRACT: preserved existing contract\n"
            println "Entity contract preserved (already exists): " + entityContractTarget
        } else {
            entityContractsFolder.toFile().mkdirs()
            entityContractTarget.toFile().bytes = entityContractSourceFile.bytes
            log_text += "\nENTITY_CONTRACT: persisted " + entityContractSourceFile + "\n"
            println "Entity contract persisted: " + entityContractSourceFile + " -> " + entityContractTarget
        }
    }
}
