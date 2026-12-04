// -----------------------------------------------------------------------------

// BODY-08-PARTIAL-GUARD.GROOVY ------------------------------------------------
// Runs AFTER the plugin copied the 14 models and BEFORE any generator. When the
// target application is incompatible, the 14 freshly copied files are removed,
// empty directories are pruned, and the generation fails with a clear message.
//
// The cleanup list is CLOSED: 4 main sources + 10 contract sources + empty
// directories. Nothing outside it is touched. src/main/java is never removed;
// src/test/java is removed only when it becomes empty.

def String guardExpectedPackage = "${properties?.package}".trim()
def String guardEntityPackage = "${properties?.entity_package_name}".trim()
def String guardEntityName = "${properties?.entity_name}".trim()

def List<String> guardFailures = []

def guardRule = 'Regra: a aplicação precisa ter exatamente 1 ApiStarter.java, com o ' +
        'package igual ao informado, e a pasta src/test/resources.'

// 1. entity_package_name -----------------------------------------------------
if (!(guardEntityPackage ==~ /^[a-z][a-z0-9_]*$/)) {
    guardFailures << 'GUARDA_PARCIAL: entity_package_name "' + guardEntityPackage +
            '" não casa ^[a-z][a-z0-9_]*$. ' +
            'Regra: o nome deve começar por letra minúscula e conter apenas letras minúsculas, ' +
            'dígitos e _. Caminho examinado: ' + srcMainJavaEntityFolder +
            '. Ação esperada: corrija entity_package_name e execute de novo. ' +
            'A geração foi desfeita.'
}

// 2. exactly one ApiStarter.java ---------------------------------------------
def List<File> guardEntryFiles = []
if (srcMainJava.toFile().isDirectory()) {
    srcMainJava.toFile().eachFileRecurse { File file ->
        if (file.isFile() && file.name == 'ApiStarter.java') {
            guardEntryFiles << file
        }
    }
}

if (guardEntryFiles.size() != 1) {
    String guardEntryDetail = guardEntryFiles.isEmpty()
            ? 'não encontrei ApiStarter.java'
            : 'encontrei ' + guardEntryFiles.size() + ' ApiStarter.java; esperava 1'
    guardFailures << 'GUARDA_PARCIAL: ' + guardEntryDetail + ' em ' + srcMainJava +
            '. ' + guardRule +
            ' Caminho examinado: ' + srcMainJava +
            '. Ação esperada: gere o shell completo antes de usar o parcial. ' +
            'A geração foi desfeita.'
}

// 3. package declared by ApiStarter ------------------------------------------
if (guardEntryFiles.size() == 1) {
    def guardEntryPackage = null
    guardEntryFiles[0].eachLine('UTF-8') { String line ->
        if (guardEntryPackage == null) {
            def matcher = line =~ /^\s*package\s+([A-Za-z_][A-Za-z0-9_.]*)\s*;/
            if (matcher.find()) {
                guardEntryPackage = matcher.group(1)
            }
        }
    }

    if (guardEntryPackage == null || guardEntryPackage != guardExpectedPackage) {
        guardFailures << 'GUARDA_PARCIAL: o ApiStarter declara ' +
                (guardEntryPackage == null ? '<pacote ausente>' : guardEntryPackage) +
                ', mas o pacote informado é ' + guardExpectedPackage + '. ' +
                guardRule +
                ' Caminho examinado: ' + guardEntryFiles[0] +
                '. Ação esperada: use -Dpackage com o pacote do ApiStarter. ' +
                'A geração foi desfeita.'
    }
}

// 4. src/test/resources ------------------------------------------------------
if (!srcTestResources.toFile().isDirectory()) {
    guardFailures << 'GUARDA_PARCIAL: src/test/resources não existe; a aplicação foi ' +
            'gerada sem pasta de testes. ' + guardRule +
            ' Caminho examinado: ' + srcTestResources +
            '. Ação esperada: regenere o shell com a pasta de testes. ' +
            'A geração foi desfeita.'
}

if (!guardFailures.isEmpty()) {
    // ---- safe cleanup: the closed list of 14 files -------------------------
    def List<String> guardMainFiles = [
            guardEntityName + '.java',
            guardEntityName + 'Controller.java',
            guardEntityName + 'Repository.java',
            guardEntityName + 'Service.java'
    ]

    def List<String> guardContractFiles = [
            'ContractAttributes.java',
            'ContractJson.java',
            'ContractKeyDiscardTest.java',
            'ContractKeyNormalizationTest.java',
            'ContractKeys.java',
            'ContractNames.java',
            'ContractNavigation.java',
            'EntityFields.java',
            'MalformedContractTest.java',
            'TechnicalIdMappingTest.java'
    ]

    guardMainFiles.each { String name ->
        File generated = srcMainJavaEntityFolder.resolve(name).toFile()
        if (generated.isFile()) {
            generated.delete()
        }
    }

    guardContractFiles.each { String name ->
        File generated = srcTestJavaEntityFolder.resolve('contract').resolve(name).toFile()
        if (generated.isFile()) {
            generated.delete()
        }
    }

    def pruneEmptyUpTo = { File start, File stopExclusive ->
        File current = start
        while (current != null && current.isDirectory() &&
                current.absolutePath != stopExclusive.absolutePath) {
            String[] children = current.list()
            if (children == null || children.length > 0) {
                break
            }
            current.delete()
            current = current.parentFile
        }
    }

    pruneEmptyUpTo(srcMainJavaEntityFolder.toFile(), srcMainJava.toFile())
    pruneEmptyUpTo(srcTestJavaEntityFolder.resolve('contract').toFile(), srcTestJava.toFile())

    File guardTestJavaRoot = srcTestJava.toFile()
    if (guardTestJavaRoot.isDirectory()) {
        String[] guardTestJavaChildren = guardTestJavaRoot.list()
        if (guardTestJavaChildren != null && guardTestJavaChildren.length == 0) {
            guardTestJavaRoot.delete()
        }
    }

    guardFailures.each { println it }
    throw new IllegalStateException(guardFailures.join('\n'))
}
