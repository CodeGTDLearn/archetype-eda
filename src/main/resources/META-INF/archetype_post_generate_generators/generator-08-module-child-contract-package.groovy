// -----------------------------------------------------------------------------

// GENERATOR-08-MODULE-CHILD-CONTRACT-PACKAGE.GROOVY --------------------------
// CONTRACT PACKAGE -----------------------------------------------------------
// Writes the namespaced contract with the `package` field rewritten to the
// parent package and removes the old contracts/contract.json after the
// rewrite. The business values are kept unchanged.

def Map moduleChildRewriteContract(Map parent, Map copyResult, String domainFolder, Path journalFile) {

    Path parentRoot = parent.parentRoot
    Path contractFile = copyResult.contractFile

    if (contractFile == null || !contractFile.toFile().isFile()) {
        abortModule('MOD-12', 'contrato ausente no pai para ' + domainFolder)
    }

    String text = contractFile.toFile().getText('UTF-8')
    String rewritten = text.replaceAll(/"package"\s*:\s*"[^"]*"/, '"package":"' + copyResult.groupPackage + '"')
    contractFile.toFile().setText(rewritten, 'UTF-8')

    Path oldContract = parentRoot
            .resolve('src')
            .resolve('test')
            .resolve('resources')
            .resolve('contracts')
            .resolve('contract.json')

    if (oldContract.toFile().isFile()) {
        oldContract.toFile().delete()
    }

    return [contractFile: contractFile, package: copyResult.groupPackage]
}