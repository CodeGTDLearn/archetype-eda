/**
 * DeriveSharedTemplates -- deriva os 14 modelos do parcial a partir da origem
 * unica do shell (src/main/resources/archetype-resources).
 *
 * Regras (Fase 1 / US1):
 *   - 13 modelos sao copiados byte a byte (Files.copy, REPLACE_EXISTING).
 *   - 1 modelo (a entidade) e transformado: a condicao inicial dos acessorios
 *     do identificador e reescrita, o bloco de autenticacao e removido e o
 *     bloco final de acessorios padrao e removido.
 *   - A derivacao e textual, deterministica e nao renderiza Velocity.
 *   - A saida e limpa antes de escrever e preserva o termino (CRLF ou sem CRLF) do template do shell.
 *
 * Entrada de build: executada pelo groovy-maven-plugin (goal execute). Resolve
 * o modulo parcial, a origem e a saida pelas propriedades
 * `eda.shell.archetype.resources` e `eda.partial.derived.resources`.
 * Chamada programatica: `derive(File shellRoot, File outputRoot)`. O parse do
 * script nao executa a entrada de build.
 */

import groovy.transform.Field

import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.StandardCopyOption

// ---------------------------------------------------------------------------
// Catalogo dos 14 modelos (fonte unica dos caminhos)
// ---------------------------------------------------------------------------

@Field final String ENTITY_RELATIVE =
        'src/main/java/__entity_package_name__/__entity_name__.java'

// Grupo MAIN: a entidade (transformada) e 3 copias.
@Field final List<String> MAIN_COPY_RELATIVES = [
        'src/main/java/__entity_package_name__/__entity_name__Controller.java',
        'src/main/java/__entity_package_name__/__entity_name__Repository.java',
        'src/main/java/__entity_package_name__/__entity_name__Service.java'
]

// Grupo CONTRACT: 10 copias.
@Field final List<String> CONTRACT_COPY_RELATIVES = [
        'src/test/java/__entity_package_name__/contract/ContractAttributes.java',
        'src/test/java/__entity_package_name__/contract/ContractJson.java',
        'src/test/java/__entity_package_name__/contract/ContractKeyDiscardTest.java',
        'src/test/java/__entity_package_name__/contract/ContractKeyNormalizationTest.java',
        'src/test/java/__entity_package_name__/contract/ContractKeys.java',
        'src/test/java/__entity_package_name__/contract/ContractNames.java',
        'src/test/java/__entity_package_name__/contract/ContractNavigation.java',
        'src/test/java/__entity_package_name__/contract/EntityFields.java',
        'src/test/java/__entity_package_name__/contract/MalformedContractTest.java',
        'src/test/java/__entity_package_name__/contract/TechnicalIdMappingTest.java'
]

@Field final List<String> COPY_RELATIVES =
        MAIN_COPY_RELATIVES + CONTRACT_COPY_RELATIVES

@Field final List<String> ALL_RELATIVES =
        [ENTITY_RELATIVE] + COPY_RELATIVES

// ---------------------------------------------------------------------------
// Marcadores do contrato de transformacao
// ---------------------------------------------------------------------------

@Field final String MARKER_ENTITY_GUARD =
        '#if(${enable_lombok_support} == "false" && ${enable_custom_entity_attributes} == "true")'

@Field final String REPLACEMENT_ENTITY_GUARD =
        '#if(${enable_lombok_support} == "false")'

@Field final String MARKER_AUTH_START =
        '#if(${enable_custom_entity_attributes} == "false")'

@Field final String MARKER_STANDARD_ACCESSORS =
        '## uses de standard attributes / accessors + mutators: id, username and password'

@Field final String MARKER_NO_ARG_CONSTRUCTOR =
        'public ${entity_name}(){'

@Field final String MARKER_END = '#end'

@Field final String MARKER_CLASS_END = '}'

@Field final String CRLF = '\r\n'

// ---------------------------------------------------------------------------
// Helpers de leitura e validacao
// ---------------------------------------------------------------------------

def absolutePath(File file) {
    return file == null ? '<null>' : file.absolutePath
}

def lineIndexes(List<String> lines, String marker) {
    List<Integer> indexes = []
    lines.eachWithIndex { String line, int index ->
        if (line == marker) {
            indexes.add(index)
        }
    }
    return indexes
}

def trimmedLineIndexes(List<String> lines, String marker) {
    List<Integer> indexes = []
    lines.eachWithIndex { String line, int index ->
        if (line.trim() == marker) {
            indexes.add(index)
        }
    }
    return indexes
}

def requireExactlyOne(int actual, String marker, File file) {
    if (actual != 1) {
        throw new IllegalStateException(
                "Required marker '${marker}' occurs ${actual} times in ${absolutePath(file)}; " +
                        "expected exactly 1.\n" +
                        "The shell template changed; update contracts/derivation-contract.md " +
                        "before building the partial.")
    }
}

def markerChanged(File file) {
    return new IllegalStateException(
            "The shell template changed in ${absolutePath(file)}; " +
                    "update contracts/derivation-contract.md before building the partial.")
}

def splitTemplateLines(String text) {
    String normalized = text
    if (normalized.endsWith(CRLF)) {
        normalized = normalized.substring(0, normalized.length() - CRLF.length())
    }
    List<String> lines = Arrays.asList(normalized.split('\r\n', -1))
    lines.eachWithIndex { String line, int index ->
        if (line.indexOf('\r') >= 0 || line.indexOf('\n') >= 0) {
            throw new IllegalStateException(
                    "The template uses a line ending other than CRLF at line ${index + 1}; " +
                            "the derivation requires CRLF.")
        }
    }
    return lines
}

def deleteRecursively(File file) {
    if (!file.exists()) {
        return
    }
    if (file.isDirectory()) {
        File[] children = file.listFiles()
        if (children == null) {
            throw new IllegalStateException(
                    "Cannot clean the derived output ${absolutePath(file)}.\n" +
                            "Remove the stale directory and run the partial build again.")
        }
        children.each { File child -> deleteRecursively(child) }
    }
    if (!file.delete()) {
        throw new IllegalStateException(
                "Cannot clean the derived output ${absolutePath(file)}.\n" +
                        "Remove the stale directory and run the partial build again.")
    }
}

// ---------------------------------------------------------------------------
// Contrato de derivacao
// ---------------------------------------------------------------------------

def derive(File shellRoot, File outputRoot) {
    if (ALL_RELATIVES.size() != 14 || COPY_RELATIVES.size() != 13) {
        throw new IllegalStateException(
                'The shared model catalog must contain 14 models (13 copies + 1 entity).')
    }

    if (shellRoot == null || !shellRoot.isDirectory()) {
        throw new IllegalStateException(
                "Shell archetype resources not found at ${absolutePath(shellRoot)}.\n" +
                        "Build the shell first (mvn -B clean install \"-Darchetype.test.skip=true\")\n" +
                        "and run the partial build from the repository root.")
    }

    ALL_RELATIVES.each { String relative ->
        File source = new File(shellRoot, relative)
        if (!source.isFile()) {
            throw new IllegalStateException(
                    "Shared model ${relative} not found in the shell source ${absolutePath(shellRoot)}.\n" +
                            "The shell tree is incomplete; restore the model before building the partial.")
        }
    }

    if (outputRoot == null) {
        throw new IllegalStateException('Derived output root is null.')
    }
    if (outputRoot.exists() && !outputRoot.isDirectory()) {
        throw new IllegalStateException(
                "Cannot clean the derived output ${absolutePath(outputRoot)}.\n" +
                        "Remove the stale directory and run the partial build again.")
    }
    String shellCanonical = shellRoot.canonicalPath
    String outputCanonical = outputRoot.canonicalPath
    if (outputCanonical == shellCanonical ||
            outputCanonical.startsWith(shellCanonical + File.separator)) {
        throw new IllegalStateException(
                "The derived output ${absolutePath(outputRoot)} must not be inside the shell source " +
                        "${absolutePath(shellRoot)}.\n" +
                        "Point eda.partial.derived.resources to a directory outside the shell tree.")
    }

    File entitySource = new File(shellRoot, ENTITY_RELATIVE)
    String entityText = new String(Files.readAllBytes(entitySource.toPath()), StandardCharsets.UTF_8)
    boolean shellEndsWithCrlf = entityText.endsWith(CRLF)
    List<String> lines = splitTemplateLines(entityText)

    List<Integer> authStarts = lineIndexes(lines, MARKER_AUTH_START)
    requireExactlyOne(authStarts.size(), MARKER_AUTH_START, entitySource)
    int authStart = authStarts.get(0)

    List<Integer> standardAccessors = lineIndexes(lines, MARKER_STANDARD_ACCESSORS)
    requireExactlyOne(standardAccessors.size(), MARKER_STANDARD_ACCESSORS, entitySource)
    int finalStart = standardAccessors.get(0)

    // A condicao dos acessorios do identificador e a primeira ocorrencia, antes
    // do bloco de autenticacao. A ocorrencia posterior, no bloco de acessorios
    // customizados, e preservada. Por isso a validacao e sensivel ao contexto.
    List<Integer> guards = lineIndexes(lines, MARKER_ENTITY_GUARD)
    int guardsBefore = guards.count { int index -> index < authStart }
    int guardsAfter = guards.count { int index -> index > authStart }
    if (guardsBefore != 1 || guardsAfter != 1) {
        throw new IllegalStateException(
                "Required marker '${MARKER_ENTITY_GUARD}' occurs ${guards.size()} times in " +
                        "${absolutePath(entitySource)} (${guardsBefore} before and ${guardsAfter} after " +
                        "the authentication block); expected exactly 1 before and 1 after.\n" +
                        "The shell template changed; update contracts/derivation-contract.md " +
                        "before building the partial.")
    }
    int idGuard = guards.find { int index -> index < authStart }

    List<Integer> anchors = trimmedLineIndexes(lines, MARKER_NO_ARG_CONSTRUCTOR)
    requireExactlyOne(anchors.size(), MARKER_NO_ARG_CONSTRUCTOR, entitySource)
    int anchor = anchors.get(0)
    if (anchor < 2 ||
            lines.get(anchor - 1).trim() != '##' ||
            lines.get(anchor - 2) != REPLACEMENT_ENTITY_GUARD) {
        throw markerChanged(entitySource)
    }
    int noArgGuard = anchor - 2
    int blankBefore = noArgGuard - 1
    if (blankBefore < 0 || !lines.get(blankBefore).trim().isEmpty()) {
        throw markerChanged(entitySource)
    }
    int authEnd = blankBefore
    while (authEnd > authStart && lines.get(authEnd).trim().isEmpty()) {
        authEnd--
    }
    if (authEnd <= authStart || lines.get(authEnd) != MARKER_END) {
        throw markerChanged(entitySource)
    }

    int classEnd = lines.size() - 1
    if (lines.get(classEnd).trim() != MARKER_CLASS_END) {
        throw markerChanged(entitySource)
    }
    int finalEnd = classEnd - 1
    while (finalEnd > finalStart && lines.get(finalEnd).trim().isEmpty()) {
        finalEnd--
    }
    if (finalEnd <= finalStart || lines.get(finalEnd) != MARKER_END) {
        throw markerChanged(entitySource)
    }

    Set<Integer> removed = new HashSet<>()
    (authStart..authEnd).each { int index -> removed.add(index) }
    (finalStart..finalEnd).each { int index -> removed.add(index) }

    List<String> derivedLines = []
    lines.eachWithIndex { String line, int index ->
        if (!removed.contains(index)) {
            derivedLines.add(index == idGuard ? REPLACEMENT_ENTITY_GUARD : line)
        }
    }
    String derivedText = derivedLines.join(CRLF) + (shellEndsWithCrlf ? CRLF : '')

    [
            'private String username;',
            'private String password;',
            'public ${entity_name}(Long ${id_field}, String username, String password)',
            'getUsername',
            'setUsername',
            'getPassword',
            'setPassword'
    ].each { String forbidden ->
        if (derivedText.contains(forbidden)) {
            throw new IllegalStateException(
                    "Derived entity still contains '${forbidden}'.\n" +
                            "The transformation did not remove the authentication block; " +
                            "update contracts/derivation-contract.md before building the partial.")
        }
    }
    boolean derivedEndsWithCrlf = derivedText.endsWith(CRLF)
    if (derivedEndsWithCrlf != shellEndsWithCrlf || derivedText.endsWith(CRLF + CRLF)) {
        throw new IllegalStateException(
                "Derived entity must preserve the shell template's trailing newline in ${absolutePath(outputRoot)}.")
    }

    deleteRecursively(outputRoot)

    File outputArchetype = new File(outputRoot, 'archetype-resources')
    if (!outputArchetype.mkdirs() && !outputArchetype.isDirectory()) {
        throw new IllegalStateException(
                "Cannot create the derived output ${absolutePath(outputArchetype)}.")
    }

    COPY_RELATIVES.each { String relative ->
        File source = new File(shellRoot, relative)
        File target = new File(outputArchetype, relative)
        target.parentFile.mkdirs()
        Files.copy(source.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING)
    }

    File entityTarget = new File(outputArchetype, ENTITY_RELATIVE)
    entityTarget.parentFile.mkdirs()
    Files.write(entityTarget.toPath(), derivedText.getBytes(StandardCharsets.UTF_8))

    println "[DeriveSharedTemplates] Shell source: ${absolutePath(shellRoot)}"
    println "[DeriveSharedTemplates] Derived output: ${absolutePath(outputRoot)}"
    println '[DeriveSharedTemplates] Wrote 14 models: 13 copied, 1 transformed.'

    return outputRoot
}

// ---------------------------------------------------------------------------
// Entrada de build (executada pelo groovy-maven-plugin)
// ---------------------------------------------------------------------------

def resolveModuleRoot = {
    File moduleRoot = null
    try {
        moduleRoot = new File(project.basedir.toString())
    } catch (MissingPropertyException ignored) {
        moduleRoot = null
    }
    if (moduleRoot == null ||
            !new File(moduleRoot, 'src/main/groovy/DeriveSharedTemplates.groovy').isFile()) {
        File cwd = new File('.').absoluteFile
        moduleRoot = [cwd, new File(cwd, 'feature-archetype')].find { File candidate ->
            new File(candidate, 'src/main/groovy/DeriveSharedTemplates.groovy').isFile()
        }
    }
    if (moduleRoot == null) {
        throw new IllegalStateException(
                'Cannot locate the partial module root (feature-archetype).')
    }
    return moduleRoot
}

def propertyValue = { String name ->
    String value = System.getProperty(name)
    if (value == null || value.trim().isEmpty()) {
        try {
            def projectProperties = project.properties
            value = projectProperties == null ? null : projectProperties.getProperty(name)
        } catch (MissingPropertyException ignored) {
            value = null
        }
    }
    return (value == null) ? '' : value.trim()
}

def resolveFile = { String explicitValue, File fallback ->
    return (explicitValue == null || explicitValue.isEmpty()) ? fallback : new File(explicitValue)
}

def moduleRoot = resolveModuleRoot()
File shellRoot = resolveFile(
        propertyValue('eda.shell.archetype.resources'),
        new File(moduleRoot, '../src/main/resources/archetype-resources').canonicalFile)
File outputRoot = resolveFile(
        propertyValue('eda.partial.derived.resources'),
        new File(moduleRoot, 'target/generated-resources'))

derive(shellRoot, outputRoot)
