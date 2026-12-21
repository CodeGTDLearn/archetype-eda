def verifier = new File("target/classes/META-INF/archetype_prompt_audit/PromptAuditVerifier.java")
def manifest = new File("target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

def parseManifest = { File f ->
    def out = []
    if (f.isFile()) {
        f.readLines("UTF-8").each { String line ->
            if (line.startsWith("entry|")) {
                def fields = [:]
                line.split("\\|", -1).drop(1).each { String part ->
                    int eq = part.indexOf('=')
                    if (eq > 0) fields[part.substring(0, eq)] = part.substring(eq + 1)
                }
                out << fields
            }
        }
    }
    out
}

def javaBin = new File(new File(System.getProperty("java.home"), "bin"),
        System.getProperty("os.name").toLowerCase().contains("windows") ? "java.exe" : "java")

def runVerifier = { File manifestFile, File record ->
    def command = [javaBin.absolutePath, verifier.absolutePath,
                   "--manifest", manifestFile.absolutePath,
                   "--record", record.absolutePath]
    ProcessBuilder pb = new ProcessBuilder(command)
    pb.redirectErrorStream(true)
    Process process = pb.start()
    String output = process.inputStream.getText("UTF-8")
    int code = process.waitFor()
    [code: code, output: output]
}

check("1.1 the packaged verifier exists", verifier.isFile())
check("1.2 the packaged manifest exists", manifest.isFile())

def entries = parseManifest(manifest)
def mandatory = entries.findAll { it.policy == "sempre" }
def optional = entries.findAll { it.policy != "sempre" }
check("1.3 the manifest carries 43 mandatory entries", mandatory.size() == 43)

def recordLine = { entry ->
    "prompt|order=${entry.order}|path=${entry.path}|seal=${entry.seal}|status=lido|condition="
}

def withRecord = { String content, Closure action ->
    File record = File.createTempFile("prompt-audit-test-", ".txt")
    try {
        record.setText(content, "UTF-8")
        action(record)
    } finally {
        record.delete()
    }
}

def withManifest = { String content, Closure action ->
    File tempManifest = File.createTempFile("prompt-audit-manifest-", ".tsv")
    try {
        tempManifest.setText(content, "UTF-8")
        action(tempManifest)
    } finally {
        tempManifest.delete()
    }
}

if (verifier.isFile() && manifest.isFile() && mandatory.size() == 43) {
    String completeContent = mandatory.collect { recordLine(it) }.join("\n") + "\n"
    withRecord(completeContent) { File completeRecord ->
        def result = runVerifier(manifest, completeRecord)
        check("1.4 complete record exits 0", result.code == 0)
        check("1.5 complete record shows the required columns and 43/43",
                result.output.contains("| Etapa | Caminho | Selo | Status | Recebidos/Esperados | Resultado |") &&
                        result.output.contains("43/43"))
        check("1.6 complete record ends with RESULTADO: BATE",
                result.output.trim().endsWith("RESULTADO: BATE"))
        def tableRows = result.output.readLines().findAll { it.startsWith("| pre-processamento |") }
        check("1.7 the table has one pre-processing row per manifest entry: ${tableRows.size()}",
                tableRows.size() == 54)
        check("2.1 the table lists the 54 paths in manifest order",
                tableRows.collect { it.split("\\|", -1)[2].trim() } == entries.collect { it.path })

        def second = runVerifier(manifest, completeRecord)
        check("1.8 the same input produces the same output and exit code",
                second.code == result.code && second.output == result.output)

        def firstOptional = optional.isEmpty() ? null : optional.first()
        if (firstOptional != null) {
            check("2.3 absence of line for a non-mandatory item is treated as nao_aplicavel",
                    result.output.readLines().any { it.contains(firstOptional.path) && it.contains("| nao_aplicavel |") })
        }
    }

    String completeWithOptional = completeContent + optional.collect {
        "prompt|order=${it.order}|path=${it.path}|seal=-|status=nao_aplicavel|condition=teste"
    }.join("\n") + "\n"
    withRecord(completeWithOptional) { File record ->
        def result = runVerifier(manifest, record)
        check("2.2 nao_aplicavel in condicional/sob-demanda keeps BATE and exits 0",
                result.code == 0 && result.output.contains("RESULTADO: BATE") &&
                        optional.every { opt ->
                            result.output.readLines().any { it.contains(opt.path) && it.contains("| nao_aplicavel |") }
                        })
    }

    if (!optional.isEmpty()) {
        def triggered = optional.first()
        String missingContent = completeContent +
                "prompt|order=${triggered.order}|path=${triggered.path}|seal=-|status=sem_selo|condition=teste\n"
        withRecord(missingContent) { File record ->
            def result = runVerifier(manifest, record)
            check("2.4 triggered item with sem_selo counts as missing and exits 1",
                    result.code == 1 && result.output.contains("RESULTADO: NAO BATE") &&
                            result.output.readLines().any { it.contains(triggered.path) && it.contains("| faltando |") })
        }
        String invalidSealContent = completeContent +
                "prompt|order=${triggered.order}|path=${triggered.path}|seal=deadbeef|status=lido|condition=teste\n"
        withRecord(invalidSealContent) { File record ->
            def result = runVerifier(manifest, record)
            check("2.5 triggered item with a divergent seal counts as missing and exits 1",
                    result.code == 1 && result.output.contains("RESULTADO: NAO BATE") &&
                            result.output.readLines().any { it.contains(triggered.path) && it.contains("| invalido |") })
        }
    }

    def mandatoryFive = mandatory.find { it.order == "5" }
    if (mandatoryFive != null) {
        String invalidNaoAplicavel = mandatory.findAll { it.order != "5" }.collect { recordLine(it) }.join("\n") + "\n" +
                "prompt|order=5|path=${mandatoryFive.path}|seal=-|status=nao_aplicavel|condition=\n"
        withRecord(invalidNaoAplicavel) { File record ->
            def result = runVerifier(manifest, record)
            check("2.6 nao_aplicavel in a sempre item is invalid and exits 1",
                    result.code == 1 && result.output.contains("RESULTADO: NAO BATE") &&
                            result.output.readLines().any { it.contains(mandatoryFive.path) && it.contains("| invalido |") })
        }
    }

    String manifestText = manifest.getText("UTF-8")
    withManifest(manifestText.readLines().findAll { !it.startsWith("entry|order=54|") }.join("\n") + "\n") { File incomplete ->
        withRecord(completeContent) { File record ->
            def result = runVerifier(incomplete, record)
            check("2.7 an incomplete manifest exits 1 and shows NAO BATE",
                    result.code == 1 && result.output.contains("RESULTADO: NAO BATE") &&
                            result.output.contains("DIVERGENCIA:"))
        }
    }
    String divergentText = manifestText.readLines().collect { String line ->
        line.startsWith("entry|order=44|") ? line.replaceFirst(/path=[^|]+/, "path=99-outro/caminho.json") : line
    }.join("\n") + "\n"
    withManifest(divergentText) { File divergent ->
        withRecord(completeContent) { File record ->
            def result = runVerifier(divergent, record)
            check("2.8 a manifest with a divergent path exits 1 and shows NAO BATE",
                    result.code == 1 && result.output.contains("RESULTADO: NAO BATE") &&
                            result.output.contains("DIVERGENCIA:"))
        }
    }
    withManifest(manifestText + "entry|order=abc|path=x|seal=12345678|policy=sempre|condition=\n") { File malformed ->
        withRecord(completeContent) { File record ->
            def result = runVerifier(malformed, record)
            check("2.9 a malformed manifest exits 2", result.code == 2)
        }
    }
    File missingManifest = new File(System.getProperty("java.io.tmpdir"), "prompt-audit-inexistente-" + System.nanoTime() + ".tsv")
    withRecord(completeContent) { File record ->
        def result = runVerifier(missingManifest, record)
        check("2.10 an unreadable/missing manifest exits 2", result.code == 2)
    }

    String missingMandatoryContent = mandatory.findAll { it.order != "10" }.collect { recordLine(it) }.join("\n") + "\n"
    withRecord(missingMandatoryContent) { File record ->
        def result = runVerifier(manifest, record)
        check("1.9 a missing mandatory seal exits 1", result.code == 1)
        check("1.10 a missing mandatory seal shows NAO BATE",
                result.output.contains("RESULTADO: NAO BATE") &&
                        !result.output.contains("RESULTADO: BATE") &&
                        result.output.contains("42/43"))
    }

    // -----------------------------------------------------------------------
    // 3. Failure robustness (Fase 3)
    // -----------------------------------------------------------------------
    def missingTen = mandatory.find { it.order == "10" }
    if (missingTen != null) {
        withRecord(missingMandatoryContent) { File record ->
            def result = runVerifier(manifest, record)
            check("3.1 missing mandatory prints DECISAO_NECESSARIA with the missing path",
                    result.code == 1 && result.output.contains("DECISAO_NECESSARIA: falta selo obrigatorio " + missingTen.path))
        }
        String semSeloContent = mandatory.collect { entry ->
            entry.order == "10"
                    ? "prompt|order=10|path=${entry.path}|seal=-|status=sem_selo|condition="
                    : recordLine(entry)
        }.join("\n") + "\n"
        withRecord(semSeloContent) { File record ->
            def result = runVerifier(manifest, record)
            check("3.2 sem_selo in a mandatory item is faltando and asks for decision",
                    result.code == 1 && result.output.contains("RESULTADO: NAO BATE") &&
                            result.output.contains("DECISAO_NECESSARIA: falta selo obrigatorio " + missingTen.path) &&
                            result.output.readLines().any { it.contains(missingTen.path) && it.contains("| faltando |") })
        }
        String invalidSeal = mandatory.collect { entry ->
            entry.order == "10"
                    ? "prompt|order=10|path=${entry.path}|seal=deadbeef|status=lido|condition="
                    : recordLine(entry)
        }.join("\n") + "\n"
        withRecord(invalidSeal) { File record ->
            def result = runVerifier(manifest, record)
            check("3.3 a divergent seal in a mandatory item is invalido and NAO BATE",
                    result.code == 1 && result.output.contains("RESULTADO: NAO BATE") &&
                            result.output.readLines().any { it.contains(missingTen.path) && it.contains("| invalido |") })
        }
    }
    def swapped = mandatory.collect { recordLine(it) }
    if (swapped.size() >= 3) {
        def tmp = swapped[1]
        swapped[1] = swapped[2]
        swapped[2] = tmp
    }
    withRecord(swapped.join("\n") + "\n") { File record ->
        def result = runVerifier(manifest, record)
        check("3.4 mandatory seals out of order are fora_de_ordem and NAO BATE",
                result.code == 1 && result.output.contains("fora_de_ordem") &&
                        result.output.contains("RESULTADO: NAO BATE"))
    }
    if (missingTen != null) {
        String missingWithContinue = missingMandatoryContent +
                "decision|choice=continuar|missing=${missingTen.path}|note=usuario%20optou%20por%20continuar\n"
        withRecord(missingWithContinue) { File record ->
            def result = runVerifier(manifest, record)
            check("3.5 decision continuar appears in the table and keeps NAO BATE",
                    result.code == 1 && result.output.contains("RESULTADO: NAO BATE") &&
                            !result.output.contains("RESULTADO: BATE") &&
                            result.output.contains("| decisao | missing=${missingTen.path} | - | choice=continuar |"))
        }
        String missingWithStop = missingMandatoryContent +
                "decision|choice=parar|missing=${missingTen.path}\n"
        withRecord(missingWithStop) { File record ->
            def result = runVerifier(manifest, record)
            check("3.6 decision parar appears in the table",
                    result.code == 1 && result.output.contains("| decisao | missing=${missingTen.path} | - | choice=parar |"))
        }
    }
    withRecord("") { File record ->
        def result = runVerifier(manifest, record)
        check("3.7 an empty record gives 0/43, faltando, NAO BATE and exit 1",
                result.code == 1 && result.output.contains("RESULTADO: NAO BATE (recebidos/esperados=0/43)") &&
                        result.output.contains("| faltando |") &&
                        result.output.contains("DECISAO_NECESSARIA: falta selo obrigatorio "))
    }
    withRecord(completeContent) { File record ->
        File missingRecord = new File(System.getProperty("java.io.tmpdir"), "prompt-audit-sem-registro-" + System.nanoTime() + ".txt")
        def result = runVerifier(manifest, missingRecord)
        check("3.8 a missing record gives 0/43, NAO BATE and exit 1",
                result.code == 1 && result.output.contains("RESULTADO: NAO BATE (recebidos/esperados=0/43)"))
    }
    withRecord(completeContent) { File record ->
        File directoryAsRecord = new File(System.getProperty("java.io.tmpdir"), "prompt-audit-dir-" + System.nanoTime())
        directoryAsRecord.mkdirs()
        try {
            def result = runVerifier(manifest, directoryAsRecord)
            check("3.9 an unreadable record path gives 0/43, NAO BATE and exit 1",
                    result.code == 1 && result.output.contains("RESULTADO: NAO BATE (recebidos/esperados=0/43)"))
        } finally {
            directoryAsRecord.deleteDir()
        }
    }

    // -----------------------------------------------------------------------
    // 4. Three stages: processing and post-processing (Fase 4)
    // -----------------------------------------------------------------------
    String stagesContent = completeContent +
            "processing|command=mvn archetype:generate -Dapi_port=8080 -Dshow_archetype_post_generate_log=true|exit=0\n" +
            "post|log=Relatorio do pos-processamento\n"
    withRecord(stagesContent) { File record ->
        def result = runVerifier(manifest, record)
        check("4.1 processing and post rows appear in the same table with BATE",
                result.code == 0 && result.output.contains("RESULTADO: BATE") &&
                        result.output.contains("| processamento |") &&
                        result.output.contains("| pos-processamento |"))
        check("4.2 the processing row masks every -Dflag=value and shows exit code and ok",
                result.output.contains("-Dapi_port=***") &&
                        result.output.contains("-Dshow_archetype_post_generate_log=***") &&
                        result.output.contains("| exit 0 |") && result.output.contains("| ok |") &&
                        !result.output.contains("8080") && !result.output.contains("-Dshow_archetype_post_generate_log=true"))
        check("4.3 the post-processing row shows the log and ok",
                result.output.contains("| pos-processamento | Relatorio do pos-processamento | - | log | - | ok |"))
    }
    String failedProcessing = completeContent +
            "processing|command=mvn archetype:generate -Dapi_port=8080|exit=2\n" +
            "post|log=log qualquer\n"
    withRecord(failedProcessing) { File record ->
        def result = runVerifier(manifest, record)
        check("4.4 a non-zero processing exit is falhou and does not change the pre-processing BATE",
                result.output.contains("| exit 2 |") && result.output.contains("| falhou |") &&
                        result.output.trim().endsWith("RESULTADO: BATE"))
    }
    withRecord(completeContent) { File record ->
        def result = runVerifier(manifest, record)
        check("4.5 absent processing and post rows are reported as pending without changing BATE",
                result.code == 0 && result.output.trim().endsWith("RESULTADO: BATE") &&
                        result.output.contains("| processamento | - | - | pendente | - | pendente |") &&
                        result.output.contains("| pos-processamento | - | - | pendente | - | pendente |"))
    }

    // -----------------------------------------------------------------------
    // 5. Convergence: proof limit, UTF-8 output and record line integrity
    // -----------------------------------------------------------------------
    String accentedPost = completeContent + "post|log=Relatório pós-processamento ção\n"
    withRecord(accentedPost) { File record ->
        def result = runVerifier(manifest, record)
        check("5.1 the report declares the proof limit before the final summary",
                result.code == 0 &&
                        result.output.contains("Limite da prova: prova que cada prompt foi aberto até o fim e percorrido; não prova que o modelo de linguagem pensou em cada regra.") &&
                        result.output.trim().endsWith("RESULTADO: BATE"))
        check("5.2 the verifier writes UTF-8 and preserves accented report text",
                result.output.contains("Relatório pós-processamento ção"))
    }
    String divergentPathContent = mandatory.collect { entry ->
        entry.order == "10"
                ? "prompt|order=10|path=99-outro/caminho.md|seal=${entry.seal}|status=lido|condition="
                : recordLine(entry)
    }.join("\n") + "\n"
    withRecord(divergentPathContent) { File record ->
        def result = runVerifier(manifest, record)
        check("5.3 a prompt line with order/path divergent from the manifest is rejected without BATE",
                result.code == 1 && result.output.contains("RESULTADO: NAO BATE") &&
                        !result.output.contains("RESULTADO: BATE") &&
                        result.output.contains("DIVERGENCIA: linha prompt diverge do manifesto"))
    }
    String incompletePromptContent = mandatory.collect { entry ->
        entry.order == "10"
                ? "prompt|order=10|seal=${entry.seal}|status=lido|condition="
                : recordLine(entry)
    }.join("\n") + "\n"
    withRecord(incompletePromptContent) { File record ->
        def result = runVerifier(manifest, record)
        check("5.4 a prompt line missing required fields is rejected without BATE",
                result.code == 1 && result.output.contains("RESULTADO: NAO BATE") &&
                        !result.output.contains("RESULTADO: BATE") &&
                        result.output.contains("DIVERGENCIA: linha prompt incompleta"))
    }
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
