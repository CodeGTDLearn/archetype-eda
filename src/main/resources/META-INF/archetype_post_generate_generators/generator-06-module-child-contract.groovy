// -----------------------------------------------------------------------------

// GENERATOR-06-MODULE-CHILD-CONTRACT.GROOVY ----------------------------------
// CONTRACT COPY --------------------------------------------------------------
// Copies the contract generated in the sandbox to the namespaced path
// src/test/resources/contracts/<domain>/contract.json. Defines a function
// only: the handler calls it after the parent, sandbox, lock and journal
// validation.

def Map moduleChildCopyContract(Path sandbox, Path parentRoot, String domainFolder,
                                Path journalFile, List<Map> pairs) {

    Path contractsFolder = sandbox
            .resolve('src')
            .resolve('test')
            .resolve('resources')
            .resolve('contracts')

    Path source = contractsFolder.resolve(domainFolder).resolve('contract.json')
    if (!source.toFile().isFile()) {
        source = contractsFolder.resolve('contract.json')
    }

    if (!source.toFile().isFile()) {
        abortModule('MOD-12', 'contrato ausente em ' + sandbox)
    }

    Path target = parentRoot
            .resolve('src')
            .resolve('test')
            .resolve('resources')
            .resolve('contracts')
            .resolve(domainFolder)
            .resolve('contract.json')

    moduleChildCopyFile(source, target, journalFile, pairs)

    return [source: source, target: target]
}