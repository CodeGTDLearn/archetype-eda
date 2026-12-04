/**
 * End-to-end gate for the PARTIAL archetype (opt-in).
 *
 * Proves the complete flow on a real application:
 *   1. generate the shell with Cliente (contract + test tree on);
 *   2. install nothing here - the partial is already installed by the caller;
 *   3. add Produto to the generated application with its own contract;
 *   4. prove the tree grew by exactly one feature package and one contract;
 *   5. prove the application POM is the same single POM;
 *   6. run `mvn test`, package the application and call both routes.
 *
 * The suite returns immediately when `eda.combined` is not `true`, so the
 * normal `mvn test` stays fast. The CI order installs the shell and the
 * partial before running it with `-Deda.combined=true`.
 *
 * Run from repo root:
 *   mvn -B test "-Deda.combined=true"
 */
if (System.getProperty("eda.combined") != "true") {
    println "SKIP: CombinedScenarioTest runs only with -Deda.combined=true"
    return
}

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

def sha256 = { File f ->
    def digest = java.security.MessageDigest.getInstance("SHA-256")
    f.withInputStream { input ->
        byte[] buffer = new byte[8192]
        int read
        while ((read = input.read(buffer)) > 0) digest.update(buffer, 0, read)
    }
    digest.digest().collect { String.format("%02x", it) }.join("")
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

def snapshot = { File root ->
    Map<String, String> files = [:]
    root.eachFileRecurse { File f ->
        if (f.isFile()) {
            String relative = root.toPath().relativize(f.toPath()).toString().replace('\\', '/')
            if (relative != "pom.xml" && !relative.startsWith("target/")) {
                files[relative] = sha256(f)
            }
        }
    }
    files
}

def tail = { String text, int lines ->
    def all = text.readLines("UTF-8")
    all.subList(Math.max(0, all.size() - lines), all.size()).join('\n')
}

int failures = 0
def check = { String name, boolean condition ->
    if (condition) {
        println "PASS: ${name}"
    } else {
        println "FAIL: ${name}"
        failures++
    }
}

def basePackage = "it.e2e"
def artifactId = "app-clientes"
def version = "0.0.1-SNAPSHOT"
def fixedContractModels = [
        "ContractAttributes.java", "ContractJson.java", "ContractKeyDiscardTest.java",
        "ContractKeyNormalizationTest.java", "ContractKeys.java", "ContractNames.java",
        "ContractNavigation.java", "EntityFields.java", "MalformedContractTest.java",
        "TechnicalIdMappingTest.java"
]
def generatedSchemaTests = [
        "SimpleAttributeFieldsTest.java", "NoExtraEntityFieldTest.java",
        "ContractRoundTripTest.java", "SavedContractMatchesGeneratedModelTest.java",
        "ContractTypeMappingTest.java"
]

File tempRoot = File.createTempDir("eda-combined-", "")
File outputDirectory = new File(tempRoot, "probe")
outputDirectory.mkdirs()

Process application = null
try {
    // -----------------------------------------------------------------------
    // 1) Shell generation
    // -----------------------------------------------------------------------
    File clienteContract = new File(outputDirectory, "cliente-contract.json")
    clienteContract.setText('{"entityName":"Cliente","attributes":[' +
            '{"name":"id","value":1},{"name":"nome","value":"Maria"}]}', "UTF-8")

    List<String> shellArgs = [
            "org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate",
            "-B",
            "-DarchetypeGroupId=com.eda-archetype",
            "-DarchetypeArtifactId=eda-archetype",
            "-DarchetypeVersion=0.0.1-SNAPSHOT",
            "-DgroupId=${basePackage}",
            "-DartifactId=${artifactId}",
            "-Dversion=${version}",
            "-Dpackage=${basePackage}",
            "-Dentity_name=Cliente",
            "-Dentity_package_name=cliente",
            "-Denable_custom_entity_attributes=true",
            "-Dcustom_entity_attributes_list=Long:id,String:nome",
            "-Denable_folder_src_test_java=true",
            "-Dentity_contract_file_path=" + clienteContract.absolutePath.replace('\\', '/'),
            "-Djava_version=21",
            "-DinteractiveMode=false",
            "-DoutputDirectory=" + outputDirectory.absolutePath.replace('\\', '/')
    ]
    def shellRun = runProcess(outputDirectory, mavenCommand(shellArgs), 300)
    File app = new File(outputDirectory, artifactId)
    check("1.1 the shell generation succeeds", shellRun.exit == 0 && app.isDirectory())
    if (shellRun.exit != 0) {
        println tail(shellRun.output, 60)
    }
    check("1.2 the generated application carries its POM", new File(app, "pom.xml").isFile())
    check("1.3 the generated application carries ApiStarter",
            new File(app, "src/main/java/it/e2e/ApiStarter.java").isFile())
    check("1.4 the shell created the Cliente feature",
            new File(app, "src/main/java/it/e2e/cliente/Cliente.java").isFile())
    check("1.5 the shell persisted the Cliente contract in the feature package",
            new File(app, "src/test/resources/it/e2e/cliente/contract/contract.json").isFile())
    check("1.6 the old contract folder does not exist",
            !new File(app, "src/test/resources/contracts").exists())

    Map<String, String> before = snapshot(app)
    File pomBefore = new File(app, "pom.xml")
    String pomBeforeText = pomBefore.getText("UTF-8")

    // -----------------------------------------------------------------------
    // 2) Partial: install the module and add Produto with its own contract
    // -----------------------------------------------------------------------
    def partialInstall = runProcess(new File(".").absoluteFile,
            mavenCommand(["-B", "-f", "feature-archetype/pom.xml", "clean", "install"]), 600)
    check("2.0 the partial installs", partialInstall.exit == 0)
    if (partialInstall.exit != 0) {
        println tail(partialInstall.output, 60)
        throw new IllegalStateException("the partial install failed")
    }

    File produtoContract = new File(outputDirectory, "produto-contract.json")
    produtoContract.setText('{"entityName":"Produto","attributes":[' +
            '{"name":"id","value":1},{"name":"nome","value":"Cadeira"}]}', "UTF-8")

    List<String> partialArgs = [
            "org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate",
            "-B",
            "-DarchetypeGroupId=com.eda-archetype",
            "-DarchetypeArtifactId=eda-feature-archetype",
            "-DarchetypeVersion=0.0.1-SNAPSHOT",
            "-DgroupId=${basePackage}",
            "-DartifactId=__eda_partial_sentinel__",
            "-Dversion=${version}",
            "-Dpackage=${basePackage}",
            "-DoutputDirectory=" + app.absolutePath.replace('\\', '/'),
            "-DinteractiveMode=false",
            "-Dentity_name=Produto",
            "-Dentity_package_name=produto",
            "-Denable_custom_entity_attributes=true",
            "-Dcustom_entity_attributes_list=Long:id,String:nome",
            "-Dcustom_entity_attribute_imports=none",
            "-Dcontract_enum_definitions=none",
            "-Dcontract_nested_type_definitions=none",
            "-Dentity_contract_file_path=" + produtoContract.absolutePath.replace('\\', '/'),
            "-Denable_lombok_support=false"
    ]
    def partialRun = runProcess(app, mavenCommand(partialArgs), 300)
    check("2.1 the partial generation succeeds", partialRun.exit == 0)
    if (partialRun.exit != 0) {
        println tail(partialRun.output, 60)
    }
    check("2.2 the sentinel never becomes a folder",
            !new File(app, "__eda_partial_sentinel__").exists())

    // -----------------------------------------------------------------------
    // 3) Tree: exactly one new feature package and one new contract
    // -----------------------------------------------------------------------
    Map<String, String> after = snapshot(app)
    def removed = before.keySet().findAll { !after.containsKey(it) }
    def changed = before.keySet().findAll { after.containsKey(it) && after[it] != before[it] }
    def added = after.keySet().findAll { !before.containsKey(it) }
    def allowedPrefixes = [
            "src/main/java/it/e2e/produto/",
            "src/test/java/it/e2e/produto/",
            "src/test/resources/it/e2e/produto/"
    ]
    def unexpected = added.findAll { String path ->
        !allowedPrefixes.any { prefix -> path.startsWith(prefix) }
    }
    check("3.1 no pre-existing file was removed: ${removed}", removed.isEmpty())
    check("3.2 no pre-existing file changed: ${changed}", changed.isEmpty())
    check("3.3 every new file belongs to the Produto package: ${unexpected}", unexpected.isEmpty())

    def mainDirs = new File(app, "src/main/java/it/e2e").listFiles()
            .findAll { it.isDirectory() }*.name.sort()
    check("3.4 the application has exactly the two feature packages: ${mainDirs}",
            mainDirs == ["cliente", "config", "produto"])
    def produtoMain = new File(app, "src/main/java/it/e2e/produto")
            .listFiles()?.findAll { it.isFile() && it.name.endsWith(".java") }*.name.sort()
    check("3.5 the partial copied the 4 main models: ${produtoMain}",
            produtoMain == ["Produto.java", "ProdutoController.java",
                            "ProdutoRepository.java", "ProdutoService.java"])
    def produtoContractFiles = new File(app, "src/test/java/it/e2e/produto/contract")
            .listFiles()?.findAll { it.isFile() }*.name ?: []
    check("3.6 the partial copied the 10 fixed contract models",
            produtoContractFiles.containsAll(fixedContractModels))
    check("3.7 generator-04 emitted the 5 schema tests",
            produtoContractFiles.containsAll(generatedSchemaTests))
    check("3.8 the partial persisted exactly 1 Produto contract",
            new File(app, "src/test/resources/it/e2e/produto/contract").listFiles()?.count {
                it.isFile() && it.name == "contract.json"
            } == 1)
    check("3.9 the Cliente contract was preserved",
            new File(app, "src/test/resources/it/e2e/cliente/contract/contract.json")
                    .getText("UTF-8") == clienteContract.getText("UTF-8"))
    check("3.10 no contract landed in the old folder",
            !new File(app, "src/test/resources/contracts").exists())

    // -----------------------------------------------------------------------
    // 4) POM: one POM, unchanged, no module section
    // -----------------------------------------------------------------------
    File pomAfter = new File(app, "pom.xml")
    String pomAfterText = pomAfter.getText("UTF-8")
    def poms = []
    app.eachFileRecurse { File f ->
        String relative = app.toPath().relativize(f.toPath()).toString().replace('\\', '/')
        if (f.isFile() && f.name == "pom.xml" && !relative.startsWith("target/")) poms << relative
    }
    def artifactIds = { String pomText ->
        (pomText =~ /<artifactId>([^<]+)<\/artifactId>/).collect { it[1] }
    }
    check("4.1 the application has exactly 1 POM: ${poms}", poms == ["pom.xml"])
    check("4.2 the POM keeps the same elements after the reformat",
            artifactIds(pomAfterText) == artifactIds(pomBeforeText))
    check("4.3 the POM declares no module section",
            !pomAfterText.contains("<modules>") && !pomAfterText.contains("<module>"))
    check("4.4 the application GAV did not change",
            pomAfterText.contains("<artifactId>${artifactId}</artifactId>") &&
                    pomAfterText.contains("<version>${version}</version>") &&
                    pomBeforeText.contains("<artifactId>${artifactId}</artifactId>"))

    // -----------------------------------------------------------------------
    // 5) The application tests and package
    // -----------------------------------------------------------------------
    def appTest = runProcess(app, mavenCommand(["-B", "test"]), 900)
    check("5.1 the application tests pass", appTest.exit == 0 &&
            appTest.output.contains("BUILD SUCCESS"))
    if (appTest.exit != 0) {
        println tail(appTest.output, 80)
    }
    File surefire = new File(app, "target/surefire-reports")
    def reports = surefire.isDirectory()
            ? surefire.listFiles().findAll { it.isFile() && it.name.endsWith(".txt") }*.name.join('\n')
            : ""
    check("5.2 the Cliente contract tests ran", reports.contains("it.e2e.cliente.contract.SimpleAttributeFieldsTest"))
    check("5.3 the Produto contract tests ran", reports.contains("it.e2e.produto.contract.SimpleAttributeFieldsTest"))

    def appPackage = runProcess(app, mavenCommand(["-B", "package", "-DskipTests"]), 900)
    File jar = new File(app, "target/${artifactId}-${version}.jar")
    check("5.4 the application packages", appPackage.exit == 0 && jar.isFile())
    if (appPackage.exit != 0) {
        println tail(appPackage.output, 80)
    }

    // -----------------------------------------------------------------------
    // 6) The two routes answer on a random free port
    // -----------------------------------------------------------------------
    def serverSocket = new ServerSocket(0)
    int port = serverSocket.localPort
    serverSocket.close()

    String javaExecutable = new File(System.getProperty("java.home"),
            "bin/java" + (isWindows ? ".exe" : "")).absolutePath
    def appCommand = [javaExecutable, "-jar", jar.absolutePath,
                      "--server.port=${port}".toString(), "--spring.datasource.url=jdbc:h2:mem:eda"]
    def appBuilder = new ProcessBuilder()
    appBuilder.command(appCommand)
    appBuilder.directory(app)
    appBuilder.redirectErrorStream(true)
    application = appBuilder.start()
    StringBuffer appLog = new StringBuffer()
    Thread appReader = Thread.startDaemon {
        try {
            application.inputStream.withReader("UTF-8") { reader ->
                reader.eachLine { String line -> appLog.append(line).append('\n') }
            }
        } catch (Throwable ignored) {
            // the process is destroyed in the finally block
        }
    }

    def client = java.net.http.HttpClient.newBuilder()
            .connectTimeout(java.time.Duration.ofSeconds(5))
            .build()
    String baseUrl = "http://localhost:${port}"
    def httpGet = { String path ->
        def request = java.net.http.HttpRequest.newBuilder(URI.create(baseUrl + path))
                .timeout(java.time.Duration.ofSeconds(10)).GET().build()
        client.send(request, java.net.http.HttpResponse.BodyHandlers.ofString())
    }
    def httpPost = { String path, String body ->
        def request = java.net.http.HttpRequest.newBuilder(URI.create(baseUrl + path))
                .timeout(java.time.Duration.ofSeconds(10))
                .header("Content-Type", "application/json")
                .POST(java.net.http.HttpRequest.BodyPublishers.ofString(body)).build()
        client.send(request, java.net.http.HttpResponse.BodyHandlers.ofString())
    }

    boolean ready = false
    long deadline = System.currentTimeMillis() + 120_000
    while (System.currentTimeMillis() < deadline && application.isAlive()) {
        try {
            if (httpGet("/api/clientes").statusCode() == 200) {
                ready = true
                break
            }
        } catch (Throwable ignored) {
            // not listening yet
        }
        Thread.sleep(500)
    }
    check("6.1 the application starts on the random port ${port}", ready)
    if (!ready) println tail(appLog.toString(), 60)

    if (ready) {
        def clientePost = httpPost("/api/clientes", '{"nome":"Maria"}')
        check("6.2 POST /api/clientes answers 200 and the created record",
                clientePost.statusCode() == 200 && clientePost.body().contains("Maria") &&
                        clientePost.body().contains("clienteId"))
        def clienteGet = httpGet("/api/clientes")
        check("6.3 GET /api/clientes lists the created record",
                clienteGet.statusCode() == 200 && clienteGet.body().contains("Maria"))

        def produtoPost = httpPost("/api/produtos", '{"nome":"Cadeira"}')
        check("6.4 POST /api/produtos answers 200 and the created record",
                produtoPost.statusCode() == 200 && produtoPost.body().contains("Cadeira") &&
                        produtoPost.body().contains("produtoId"))
        def produtoGet = httpGet("/api/produtos")
        check("6.5 GET /api/produtos lists the created record",
                produtoGet.statusCode() == 200 && produtoGet.body().contains("Cadeira"))
    } else {
        check("6.2 POST /api/clientes answers 200 and the created record", false)
        check("6.3 GET /api/clientes lists the created record", false)
        check("6.4 POST /api/produtos answers 200 and the created record", false)
        check("6.5 GET /api/produtos lists the created record", false)
    }
} finally {
    if (application != null) {
        try {
            application.destroy()
            if (!application.waitFor(10, java.util.concurrent.TimeUnit.SECONDS)) {
                application.destroyForcibly()
            }
        } catch (Throwable ignored) {
            // best effort
        }
    }
    deleteTreeWithRetry(tempRoot)
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
