/**
 * PARITY ORACLE — synthetic proof of the shared feature slice.
 *
 * What this suite proves:
 *  1. two identical trees produce no differences;
 *  2. an extra line is reported as "conteúdo difere";
 *  3. an extra file is reported as "faltando na esquerda";
 *  4. a deleted file is reported as "faltando na direita";
 *  5. different base package/entity names do not create differences.
 *
 * The real end-to-end comparison (shell x partial) is opt-in and belongs to
 * Fase 3; it runs only with `mvn -B test "-Deda.verify.parity=true"`.
 * This suite runs in the default build and never generates an application.
 */

int failures = 0
def check = { String name, boolean condition ->
    if (condition) {
        println "PASS: ${name}"
    } else {
        println "FAIL: ${name}"
        failures++
    }
}

def normalizeText = { String text, String basePackage, String entityPackage, String entityName ->
    String basePath = basePackage.replace('.', '/')
    return text
            .replace(basePath, "__base_path__")
            .replace(basePackage, "__base__")
            .replace(entityPackage, "__entity_package__")
            .replace(entityName, "__entity__")
}

def snapshot = { File root, Map names ->
    Map<String, String> files = [:]
    root.eachFileRecurse { File f ->
        if (f.isFile()) {
            String relative = root.toPath().relativize(f.toPath()).toString().replace('\\', '/')
            files[relative] = normalizeText(f.getText("UTF-8"),
                    names.basePackage, names.entityPackage, names.entityName)
        }
    }
    return files
}

def differences = { File left, File right, Map leftNames, Map rightNames ->
    Map<String, String> leftMap = snapshot(left, leftNames)
    Map<String, String> rightMap = snapshot(right, rightNames)
    Set<String> paths = new TreeSet<String>()
    paths.addAll(leftMap.keySet())
    paths.addAll(rightMap.keySet())
    List<Map<String, String>> result = []
    paths.each { String path ->
        if (!leftMap.containsKey(path)) {
            result << [kind: "faltando na esquerda", relativePath: path]
        } else if (!rightMap.containsKey(path)) {
            result << [kind: "faltando na direita", relativePath: path]
        } else if (leftMap[path] != rightMap[path]) {
            result << [kind: "conteúdo difere", relativePath: path]
        }
    }
    result.sort { a, b ->
        a.relativePath == b.relativePath ? a.kind <=> b.kind : a.relativePath <=> b.relativePath
    }
    return result
}

File tempRoot = File.createTempDir("eda-parity-synth-", "")
def names = [basePackage: "it.parity", entityPackage: "produto", entityName: "Produto"]
def writeFile = { File root, String relative, String text ->
    File f = new File(root, relative)
    f.parentFile?.mkdirs()
    f.setText(text, "UTF-8")
    return f
}
def tree = { String name ->
    File dir = new File(tempRoot, name)
    dir.mkdirs()
    return dir
}

File left1 = tree("case1-left")
File right1 = tree("case1-right")
writeFile(left1, "src/main/java/it/parity/produto/Produto.java", "package it.parity.produto;\nclass Produto {}\n")
writeFile(right1, "src/main/java/it/parity/produto/Produto.java", "package it.parity.produto;\nclass Produto {}\n")
check("1. identical trees produce no differences", differences(left1, right1, names, names).isEmpty())

File left2 = tree("case2-left")
File right2 = tree("case2-right")
writeFile(left2, "src/main/java/it/parity/produto/Produto.java", "class Produto {}\n")
writeFile(right2, "src/main/java/it/parity/produto/Produto.java", "class Produto {}\n// extra\n")
check("2. an extra line is reported as conteúdo difere",
        differences(left2, right2, names, names).any {
            it.kind == "conteúdo difere" && it.relativePath == "src/main/java/it/parity/produto/Produto.java"
        })

File left3 = tree("case3-left")
File right3 = tree("case3-right")
writeFile(left3, "a.txt", "a\n")
writeFile(right3, "a.txt", "a\n")
writeFile(right3, "extra.txt", "extra\n")
check("3. an extra file is reported as faltando na esquerda",
        differences(left3, right3, names, names).any {
            it.kind == "faltando na esquerda" && it.relativePath == "extra.txt"
        })

File left4 = tree("case4-left")
File right4 = tree("case4-right")
writeFile(left4, "a.txt", "a\n")
writeFile(left4, "deleted.txt", "gone\n")
writeFile(right4, "a.txt", "a\n")
check("4. a deleted file is reported as faltando na direita",
        differences(left4, right4, names, names).any {
            it.kind == "faltando na direita" && it.relativePath == "deleted.txt"
        })

File left5 = tree("case5-left")
File right5 = tree("case5-right")
writeFile(left5, "src/main/java/Entity.java", "package it.parity.produto;\nclass Produto {}\n")
writeFile(right5, "src/main/java/Entity.java", "package it.outro.outra;\nclass Outro {}\n")
def leftNames = [basePackage: "it.parity", entityPackage: "produto", entityName: "Produto"]
def rightNames = [basePackage: "it.outro", entityPackage: "outra", entityName: "Outro"]
check("5. different names are normalized before comparing",
        differences(left5, right5, leftNames, rightNames).isEmpty())

tempRoot.deleteDir()

if (System.getProperty("eda.verify.parity") != "true") {
    println "SKIP: ParityOracleTest runs only with -Deda.verify.parity=true"
} else {
    def isWindows = System.getProperty("os.name").toLowerCase().contains("win")
    def mavenHome = System.getProperty("maven.home")
    def mavenExecutable = mavenHome
            ? new File(mavenHome, "bin/" + (isWindows ? "mvn.cmd" : "mvn"))
            : null
    def mavenCommand = { List<String> args ->
        List<String> command = new ArrayList<String>()
        if (mavenExecutable != null && mavenExecutable.isFile()) {
            if (isWindows) {
                command.add("cmd.exe")
                command.add("/c")
                command.add(mavenExecutable.absolutePath)
            } else {
                command.add(mavenExecutable.absolutePath)
            }
        } else if (isWindows) {
            command.add("cmd.exe")
            command.add("/c")
            command.add("mvn")
        } else {
            command.add("mvn")
        }
        args.each { command.add(it.toString()) }
        return command
    }

    def runProcess = { File dir, List<String> command, long timeoutSeconds ->
        def pb = new ProcessBuilder()
        pb.command(command)
        pb.directory(dir)
        pb.redirectErrorStream(true)
        Process process = pb.start()
        StringBuffer output = new StringBuffer()
        Thread reader = Thread.startDaemon {
            try {
                process.inputStream.withReader("UTF-8") { readerStream ->
                    readerStream.eachLine { String line -> output.append(line).append('\n') }
                }
            } catch (Throwable ignored) {
                // the process may be destroyed before the stream drains
            }
        }
        boolean finished = process.waitFor(timeoutSeconds, java.util.concurrent.TimeUnit.SECONDS)
        if (!finished) {
            process.destroyForcibly()
            reader.join(5000)
            return [exit: -1, output: output.toString(), timedOut: true]
        }
        reader.join(5000)
        return [exit: process.exitValue(), output: output.toString(), timedOut: false]
    }

    def deleteTree
    deleteTree = { File file ->
        if (file == null || !file.exists()) return
        if (file.isDirectory()) file.listFiles()?.each { child -> deleteTree(child) }
        file.setWritable(true)
        file.delete()
    }
    def deleteTreeWithRetry = { File root ->
        for (int attempt = 0; attempt < 5; attempt++) {
            try {
                deleteTree(root)
                if (root == null || !root.exists()) return
            } catch (Throwable ignored) {
                // Windows may still hold a handle; retry
            }
            Thread.sleep(300)
        }
    }

    def slicePaths = [
            "src/main/java/it/parity/produto/Produto.java",
            "src/main/java/it/parity/produto/ProdutoController.java",
            "src/main/java/it/parity/produto/ProdutoRepository.java",
            "src/main/java/it/parity/produto/ProdutoService.java",
            "src/test/java/it/parity/produto/contract/ContractAttributes.java",
            "src/test/java/it/parity/produto/contract/ContractJson.java",
            "src/test/java/it/parity/produto/contract/ContractKeyDiscardTest.java",
            "src/test/java/it/parity/produto/contract/ContractKeyNormalizationTest.java",
            "src/test/java/it/parity/produto/contract/ContractKeys.java",
            "src/test/java/it/parity/produto/contract/ContractNames.java",
            "src/test/java/it/parity/produto/contract/ContractNavigation.java",
            "src/test/java/it/parity/produto/contract/EntityFields.java",
            "src/test/java/it/parity/produto/contract/MalformedContractTest.java",
            "src/test/java/it/parity/produto/contract/TechnicalIdMappingTest.java",
            "src/test/java/it/parity/produto/contract/SimpleAttributeFieldsTest.java",
            "src/test/java/it/parity/produto/contract/NoExtraEntityFieldTest.java",
            "src/test/java/it/parity/produto/contract/ContractRoundTripTest.java",
            "src/test/java/it/parity/produto/contract/SavedContractMatchesGeneratedModelTest.java",
            "src/test/java/it/parity/produto/contract/ContractTypeMappingTest.java",
            "src/test/resources/it/parity/produto/contract/contract.json"
    ]
    def featureSlice = { File app ->
        File slice = File.createTempDir("eda-parity-slice-", "")
        List<String> missing = []
        slicePaths.each { String relative ->
            File source = new File(app, relative)
            if (!source.isFile()) {
                missing << relative
            } else {
                File target = new File(slice, relative)
                target.parentFile.mkdirs()
                target.bytes = source.bytes
            }
        }
        if (!missing.isEmpty()) {
            throw new IllegalStateException("missing slice files: ${missing}")
        }
        return slice
    }

    File parityRoot = File.createTempDir("eda-parity-", "")
    File fullSlice = null
    File partialSlice = null
    try {
        String basePackage = "it.parity"
        String entityName = "Produto"
        String entityPackage = "produto"
        String contractText = '{"entityName":"Produto","attributes":[{"name":"id","value":1},{"name":"nome","value":"Cadeira"}]}'
        String customAttributes = "Long:id,String:nome"
        String fullArtifactId = "app-parity-full"
        String partialAppArtifactId = "app-parity-partial"
        String partialSentinelArtifactId = "__eda_partial_sentinel__"
        String auxEntityName = "Cliente"
        String auxEntityPackage = "cliente"
        String javaVersion = "21"
        def scenarioNames = [basePackage: basePackage, entityPackage: entityPackage, entityName: entityName]

        File produtoContract = new File(parityRoot, "produto-contract.json")
        produtoContract.setText(contractText, "UTF-8")
        File clienteContract = new File(parityRoot, "cliente-contract.json")
        clienteContract.setText('{"entityName":"Cliente","attributes":[{"name":"id","value":1},{"name":"nome","value":"Maria"}]}', "UTF-8")

        File fullOutput = new File(parityRoot, "full")
        fullOutput.mkdirs()
        List<String> fullArgs = [
                "org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate",
                "-B",
                "-DarchetypeGroupId=com.eda-archetype",
                "-DarchetypeArtifactId=eda-archetype",
                "-DarchetypeVersion=0.0.1-SNAPSHOT",
                "-DgroupId=${basePackage}",
                "-DartifactId=${fullArtifactId}",
                "-Dversion=0.0.1-SNAPSHOT",
                "-Dpackage=${basePackage}",
                "-Dentity_name=${entityName}",
                "-Dentity_package_name=${entityPackage}",
                "-Denable_custom_entity_attributes=true",
                "-Dcustom_entity_attributes_list=${customAttributes}",
                "-Dcustom_entity_attribute_imports=none",
                "-Dcontract_enum_definitions=none",
                "-Dcontract_nested_type_definitions=none",
                "-Dentity_contract_file_path=${produtoContract.absolutePath.replace('\\', '/')}",
                "-Denable_lombok_support=false",
                "-Denable_folder_src_test_java=true",
                "-Denable_jwt_authentication=false",
                "-Djava_version=${javaVersion}",
                "-DinteractiveMode=false",
                "-DoutputDirectory=${fullOutput.absolutePath.replace('\\', '/')}"
        ]
        def fullRun = runProcess(fullOutput, mavenCommand(fullArgs), 120)
        File fullApp = new File(fullOutput, fullArtifactId)
        check("the full path generated ${fullArtifactId}",
                fullRun.exit == 0 && !fullRun.timedOut && fullApp.isDirectory())
        if (fullRun.exit != 0 || fullRun.timedOut) println fullRun.output

        File partialOutput = new File(parityRoot, "partial")
        partialOutput.mkdirs()
        List<String> auxArgs = [
                "org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate",
                "-B",
                "-DarchetypeGroupId=com.eda-archetype",
                "-DarchetypeArtifactId=eda-archetype",
                "-DarchetypeVersion=0.0.1-SNAPSHOT",
                "-DgroupId=${basePackage}",
                "-DartifactId=${partialAppArtifactId}",
                "-Dversion=0.0.1-SNAPSHOT",
                "-Dpackage=${basePackage}",
                "-Dentity_name=${auxEntityName}",
                "-Dentity_package_name=${auxEntityPackage}",
                "-Denable_custom_entity_attributes=true",
                "-Dcustom_entity_attributes_list=${customAttributes}",
                "-Dcustom_entity_attribute_imports=none",
                "-Dcontract_enum_definitions=none",
                "-Dcontract_nested_type_definitions=none",
                "-Dentity_contract_file_path=${clienteContract.absolutePath.replace('\\', '/')}",
                "-Denable_lombok_support=false",
                "-Denable_folder_src_test_java=true",
                "-Denable_jwt_authentication=false",
                "-Djava_version=${javaVersion}",
                "-DinteractiveMode=false",
                "-DoutputDirectory=${partialOutput.absolutePath.replace('\\', '/')}"
        ]
        def auxRun = runProcess(partialOutput, mavenCommand(auxArgs), 120)
        File partialApp = new File(partialOutput, partialAppArtifactId)
        check("the auxiliary app generated ${partialAppArtifactId}",
                auxRun.exit == 0 && !auxRun.timedOut && partialApp.isDirectory())
        if (auxRun.exit != 0 || auxRun.timedOut) println auxRun.output

        def partialInstall = runProcess(new File(".").absoluteFile,
                mavenCommand(["-B", "-f", "feature-archetype/pom.xml", "clean", "install"]), 600)
        check("the partial archetype installed", partialInstall.exit == 0 && !partialInstall.timedOut)
        if (partialInstall.exit != 0 || partialInstall.timedOut) println partialInstall.output

        List<String> partialArgs = [
                "org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate",
                "-B",
                "-DarchetypeGroupId=com.eda-archetype",
                "-DarchetypeArtifactId=eda-feature-archetype",
                "-DarchetypeVersion=0.0.1-SNAPSHOT",
                "-DgroupId=${basePackage}",
                "-DartifactId=${partialSentinelArtifactId}",
                "-Dversion=0.0.1-SNAPSHOT",
                "-Dpackage=${basePackage}",
                "-DinteractiveMode=false",
                "-DoutputDirectory=${partialApp.absolutePath.replace('\\', '/')}",
                "-Dentity_name=${entityName}",
                "-Dentity_package_name=${entityPackage}",
                "-Denable_custom_entity_attributes=true",
                "-Dcustom_entity_attributes_list=${customAttributes}",
                "-Dcustom_entity_attribute_imports=none",
                "-Dcontract_enum_definitions=none",
                "-Dcontract_nested_type_definitions=none",
                "-Dentity_contract_file_path=${produtoContract.absolutePath.replace('\\', '/')}",
                "-Denable_lombok_support=false"
        ]
        def partialRun = runProcess(partialApp, mavenCommand(partialArgs), 120)
        check("the partial added ${entityName} to the auxiliary app", partialRun.exit == 0 && !partialRun.timedOut)
        if (partialRun.exit != 0 || partialRun.timedOut) println partialRun.output

        fullSlice = featureSlice(fullApp)
        partialSlice = featureSlice(partialApp)
        int comparedFiles = snapshot(fullSlice, scenarioNames).size()
        def diffs = differences(fullSlice, partialSlice, scenarioNames, scenarioNames)
        println "[parity] compared files: ${comparedFiles}"
        diffs.each { println "${it.kind}: ${it.relativePath}" }
        println "[parity] differences: ${diffs.size()}"
        check("the two paths produce the same feature slice", diffs.isEmpty())

        File fullProduto = new File(fullSlice, "src/main/java/it/parity/produto/Produto.java")
        fullProduto.append("\n// parity probe\n", "UTF-8")
        def mutated = differences(fullSlice, partialSlice, scenarioNames, scenarioNames)
        boolean detected = mutated.any {
            it.kind == "conteúdo difere" && it.relativePath == "src/main/java/it/parity/produto/Produto.java"
        }
        if (detected) {
            println "PASS: the oracle detects a mutated feature file"
        }
        check("the mutated feature file is detected as conteúdo difere", detected)
    } finally {
        if (fullSlice != null) deleteTreeWithRetry(fullSlice)
        if (partialSlice != null) deleteTreeWithRetry(partialSlice)
        deleteTreeWithRetry(parityRoot)
    }
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) {
    throw new RuntimeException("${failures} CHECK(S) FAILED")
}
