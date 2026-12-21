import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Verificador determinístico da auditoria dos selos e etapas.
 *
 * Execução em modo source-file, sem biblioteca externa:
 *   java PromptAuditVerifier.java --manifest <manifesto> --record <registro>
 */
public class PromptAuditVerifier {

    private static final String DEFAULT_RECORD =
            Paths.get(System.getProperty("user.home"), ".eda-archetype", "prompt-audit", "last-run.txt").toString();
    private static final String REQUIRED_POLICY = "sempre";
    private static final int EXPECTED = 43;

    private static final class ManifestEntry {
        int order;
        String path;
        String seal;
        String policy;
        String condition;
    }

    private static final class RecordLine {
        String type;
        int index;
        Map<String, String> fields = new LinkedHashMap<>();
    }

    public static void main(String[] args) {
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(new FileOutputStream(FileDescriptor.err), true, StandardCharsets.UTF_8));
        System.exit(run(args));
    }

    private static int run(String[] args) {
        String manifestArg = null;
        String recordArg = null;
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if ("--manifest".equals(arg) && i + 1 < args.length) {
                manifestArg = args[++i];
            } else if ("--record".equals(arg) && i + 1 < args.length) {
                recordArg = args[++i];
            } else {
                return usage("Argumento inválido ou incompleto: " + arg);
            }
        }
        if (manifestArg == null) {
            return usage("Parâmetro obrigatório --manifest ausente.");
        }
        if (recordArg == null) {
            recordArg = DEFAULT_RECORD;
        }

        List<ManifestEntry> entries;
        try {
            entries = readManifest(Paths.get(manifestArg));
        } catch (Exception e) {
            System.err.println("ERRO: manifesto inválido: " + e.getMessage());
            return 2;
        }

        List<String> manifestProblems = checkManifestIntegrity(entries);
        List<RecordLine> record = readRecord(Paths.get(recordArg));
        List<String> recordProblems = checkRecordIntegrity(entries, record);
        return verifyAndPrint(entries, record, manifestProblems, recordProblems);
    }

    private static List<String> checkRecordIntegrity(List<ManifestEntry> entries, List<RecordLine> record) {
        List<String> problems = new ArrayList<>();
        Map<Integer, String> manifestPathByOrder = new LinkedHashMap<>();
        for (ManifestEntry entry : entries) {
            manifestPathByOrder.put(entry.order, entry.path);
        }
        for (RecordLine line : record) {
            if (!"prompt".equals(line.type)) {
                continue;
            }
            String orderRaw = line.fields.get("order");
            String path = line.fields.get("path");
            String status = line.fields.get("status");
            if (orderRaw == null || orderRaw.isEmpty()
                    || path == null || path.isEmpty()
                    || status == null || status.isEmpty()) {
                problems.add("linha prompt incompleta: campos obrigatorios order, path e status");
                continue;
            }
            int order;
            try {
                order = Integer.parseInt(orderRaw);
            } catch (NumberFormatException e) {
                problems.add("linha prompt com order invalido: " + orderRaw);
                continue;
            }
            if (!manifestPathByOrder.containsKey(order) || !manifestPathByOrder.get(order).equals(path)) {
                problems.add("linha prompt diverge do manifesto: order " + orderRaw + " path " + path);
            }
            if (!("lido".equals(status) || "nao_aplicavel".equals(status) || "sem_selo".equals(status))) {
                problems.add("linha prompt com status invalido: " + status);
            }
        }
        return problems;
    }

    private static List<String> checkManifestIntegrity(List<ManifestEntry> entries) {
        List<String> problems = new ArrayList<>();
        if (entries.size() != 54) {
            problems.add("manifesto deve ter 54 entradas; encontrado " + entries.size());
        }
        java.util.Set<Integer> orders = new java.util.HashSet<>();
        java.util.Set<String> paths = new java.util.HashSet<>();
        java.util.Set<String> seals = new java.util.HashSet<>();
        int sempre = 0;
        int condicional = 0;
        int sobDemanda = 0;
        for (ManifestEntry entry : entries) {
            if (!orders.add(entry.order)) {
                problems.add("order duplicado: " + entry.order);
            }
            if (!paths.add(entry.path)) {
                problems.add("path duplicado: " + entry.path);
            }
            if (!entry.seal.matches("[0-9a-f]{8}")) {
                problems.add("selo invalido no manifesto: order " + entry.order);
            }
            if (!seals.add(entry.seal)) {
                problems.add("selo duplicado no manifesto: " + entry.seal);
            }
            if (REQUIRED_POLICY.equals(entry.policy)) {
                sempre++;
                if (entry.order > 43) {
                    problems.add("politica sempre fora da ordem 1..43: " + entry.order);
                }
                if (entry.condition != null && !entry.condition.isEmpty()) {
                    problems.add("condition deve ser vazia em sempre: order " + entry.order);
                }
                if (entry.path.startsWith("12-templates-de-contrato/")
                        || entry.path.startsWith("13-referencias-normativas-do-procedimento/")) {
                    problems.add("path divergente para sempre: order " + entry.order);
                }
            } else if ("condicional".equals(entry.policy)) {
                condicional++;
                if (entry.order < 44 || entry.order > 49) {
                    problems.add("politica condicional fora da ordem 44..49: " + entry.order);
                }
                if (!entry.path.startsWith("12-templates-de-contrato/")) {
                    problems.add("path divergente para condicional: order " + entry.order);
                }
                if (entry.condition == null || entry.condition.trim().isEmpty()) {
                    problems.add("condition ausente em condicional: order " + entry.order);
                }
            } else if ("sob-demanda".equals(entry.policy)) {
                sobDemanda++;
                if (entry.order < 50 || entry.order > 54) {
                    problems.add("politica sob-demanda fora da ordem 50..54: " + entry.order);
                }
                if (!entry.path.startsWith("13-referencias-normativas-do-procedimento/")) {
                    problems.add("path divergente para sob-demanda: order " + entry.order);
                }
                if (entry.condition == null || entry.condition.trim().isEmpty()) {
                    problems.add("condition ausente em sob-demanda: order " + entry.order);
                }
            } else {
                problems.add("politica desconhecida: " + entry.policy);
            }
        }
        for (int order = 1; order <= 54; order++) {
            if (!orders.contains(order)) {
                problems.add("order ausente: " + order);
            }
        }
        if (sempre != 43) {
            problems.add("manifesto deve ter 43 itens sempre; encontrado " + sempre);
        }
        if (condicional != 6) {
            problems.add("manifesto deve ter 6 condicionais; encontrado " + condicional);
        }
        if (sobDemanda != 5) {
            problems.add("manifesto deve ter 5 sob-demanda; encontrado " + sobDemanda);
        }
        return problems;
    }

    private static int usage(String reason) {
        System.err.println("ERRO: " + reason);
        System.err.println("Uso: java PromptAuditVerifier.java --manifest <manifesto> [--record <registro>]");
        System.err.println("  --manifest <manifesto>: caminho do manifesto (obrigatório)");
        System.err.println("  --record <registro>: caminho do registro (opcional; padrão " + DEFAULT_RECORD + ")");
        return 2;
    }

    private static List<ManifestEntry> readManifest(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<ManifestEntry> entries = new ArrayList<>();
        for (int lineNumber = 0; lineNumber < lines.size(); lineNumber++) {
            String line = lines.get(lineNumber);
            if (line.trim().isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] parts = line.split("\\|", -1);
            String type = parts[0].trim();
            if (!"entry".equals(type)) {
                throw new IOException("linha " + (lineNumber + 1) + ": tipo desconhecido '" + type + "'");
            }
            Map<String, String> fields = parseFields(parts);
            ManifestEntry entry = new ManifestEntry();
            entry.order = parseOrder(required(fields, "order", lineNumber));
            entry.path = required(fields, "path", lineNumber);
            entry.seal = required(fields, "seal", lineNumber);
            entry.policy = required(fields, "policy", lineNumber);
            entry.condition = fields.getOrDefault("condition", "");
            entries.add(entry);
        }
        entries.sort(Comparator.comparingInt(e -> e.order));
        return entries;
    }

    private static Map<String, String> parseFields(String[] parts) {
        Map<String, String> fields = new LinkedHashMap<>();
        for (int i = 1; i < parts.length; i++) {
            String part = parts[i];
            int eq = part.indexOf('=');
            if (eq <= 0) {
                continue;
            }
            String key = part.substring(0, eq).trim();
            String value = decode(part.substring(eq + 1));
            fields.put(key, value);
        }
        return fields;
    }

    private static String required(Map<String, String> fields, String key, int lineNumber) throws IOException {
        String value = fields.get(key);
        if (value == null || value.isEmpty()) {
            throw new IOException("linha " + (lineNumber + 1) + ": campo obrigatório ausente '" + key + "'");
        }
        return value;
    }

    private static int parseOrder(String value) throws IOException {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IOException("order inválido: '" + value + "'");
        }
    }

    private static List<RecordLine> readRecord(Path path) {
        List<RecordLine> lines = new ArrayList<>();
        if (!Files.exists(path) || !Files.isRegularFile(path)) {
            return lines;
        }
        List<String> raw;
        try {
            raw = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return lines;
        }
        for (int lineIndex = 0; lineIndex < raw.size(); lineIndex++) {
            String line = raw.get(lineIndex);
            if (line.trim().isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] parts = line.split("\\|", -1);
            RecordLine rec = new RecordLine();
            rec.type = parts[0].trim();
            rec.index = lineIndex;
            for (int i = 1; i < parts.length; i++) {
                String part = parts[i];
                int eq = part.indexOf('=');
                if (eq <= 0) {
                    continue;
                }
                String key = part.substring(0, eq).trim();
                rec.fields.put(key, decode(part.substring(eq + 1)));
            }
            lines.add(rec);
        }
        return lines;
    }

    private static RecordLine promptLineFor(List<RecordLine> record, ManifestEntry entry) {
        String order = String.valueOf(entry.order);
        for (RecordLine line : record) {
            if ("prompt".equals(line.type)
                    && order.equals(line.fields.get("order"))
                    && entry.path.equals(line.fields.get("path"))) {
                return line;
            }
        }
        return null;
    }

    private static int verifyAndPrint(List<ManifestEntry> entries, List<RecordLine> record,
                                      List<String> manifestProblems, List<String> recordProblems) {
        List<String> statuses = new ArrayList<>();
        List<Boolean> mandatory = new ArrayList<>();
        List<String> missingMandatory = new ArrayList<>();
        int received = 0;
        int triggeredMissing = 0;
        int lastMandatoryIndex = -1;

        for (ManifestEntry entry : entries) {
            boolean isMandatory = REQUIRED_POLICY.equals(entry.policy);
            mandatory.add(isMandatory);
            RecordLine line = promptLineFor(record, entry);
            String lineStatus = line == null ? null : line.fields.get("status");
            String lineSeal = line == null ? null : line.fields.get("seal");
            String status;
            if (isMandatory) {
                if (line != null && "nao_aplicavel".equals(lineStatus)) {
                    status = "invalido";
                } else if (line != null && "lido".equals(lineStatus) && !entry.seal.equals(lineSeal)) {
                    status = "invalido";
                } else if (line != null && "lido".equals(lineStatus) && entry.seal.equals(lineSeal)) {
                    if (line.index < lastMandatoryIndex) {
                        status = "fora_de_ordem";
                    } else {
                        status = "lido";
                        received++;
                        lastMandatoryIndex = line.index;
                    }
                } else {
                    status = "faltando";
                }
                if (!"lido".equals(status)) {
                    missingMandatory.add(entry.path);
                }
            } else {
                if (line == null || "nao_aplicavel".equals(lineStatus)) {
                    status = "nao_aplicavel";
                } else if ("lido".equals(lineStatus) && entry.seal.equals(lineSeal)) {
                    status = "lido";
                } else if ("sem_selo".equals(lineStatus)) {
                    status = "faltando";
                    triggeredMissing++;
                } else {
                    status = "invalido";
                    triggeredMissing++;
                }
            }
            statuses.add(status);
        }

        boolean bate = manifestProblems.isEmpty() && recordProblems.isEmpty()
                && received == EXPECTED && triggeredMissing == 0;
        String result = bate ? "BATE" : "NAO BATE";

        System.out.println("| Etapa | Caminho | Selo | Status | Recebidos/Esperados | Resultado |");
        System.out.println("|---|---|---|---|---|---|");
        int running = 0;
        for (int i = 0; i < entries.size(); i++) {
            ManifestEntry entry = entries.get(i);
            String status = statuses.get(i);
            if (mandatory.get(i) && "lido".equals(status)) {
                running++;
            }
            String sealCell = "lido".equals(status) ? entry.seal : "-";
            System.out.println("| pre-processamento | " + entry.path + " | " + sealCell + " | "
                    + status + " | " + running + "/" + EXPECTED + " | " + result + " |");
        }
        RecordLine processing = null;
        RecordLine post = null;
        for (RecordLine line : record) {
            if ("processing".equals(line.type) && processing == null) {
                processing = line;
            }
            if ("post".equals(line.type) && post == null) {
                post = line;
            }
        }
        if (processing != null) {
            String command = processing.fields.getOrDefault("command", "");
            String exitRaw = processing.fields.getOrDefault("exit", "");
            int exitCode;
            try {
                exitCode = Integer.parseInt(exitRaw);
            } catch (NumberFormatException e) {
                exitCode = -1;
            }
            String stageResult = exitCode == 0 ? "ok" : "falhou";
            System.out.println("| processamento | " + maskFlags(command) + " | - | exit " + exitRaw
                    + " | - | " + stageResult + " |");
        } else {
            System.out.println("| processamento | - | - | pendente | - | pendente |");
        }
        if (post != null) {
            String log = post.fields.getOrDefault("log", "");
            String displayLog = log.replace("\r\n", "\\n").replace("\n", "\\n").replace("\r", "\\n");
            String stageResult = displayLog.trim().isEmpty() ? "falhou" : "ok";
            System.out.println("| pos-processamento | " + displayLog + " | - | log | - | " + stageResult + " |");
        } else {
            System.out.println("| pos-processamento | - | - | pendente | - | pendente |");
        }
        for (RecordLine line : record) {
            if ("decision".equals(line.type)) {
                String choice = line.fields.getOrDefault("choice", "");
                String missing = line.fields.getOrDefault("missing", "");
                System.out.println("| decisao | missing=" + missing + " | - | choice=" + choice
                        + " | - | " + result + " |");
            }
        }
        for (String problem : manifestProblems) {
            System.out.println("DIVERGENCIA: " + problem);
        }
        for (String problem : recordProblems) {
            System.out.println("DIVERGENCIA: " + problem);
        }
        for (String missingPath : missingMandatory) {
            System.out.println("DECISAO_NECESSARIA: falta selo obrigatorio " + missingPath);
        }
        System.out.println("Limite da prova: prova que cada prompt foi aberto até o fim e percorrido; "
                + "não prova que o modelo de linguagem pensou em cada regra.");
        if (bate) {
            System.out.println("RESULTADO: BATE");
        } else {
            System.out.println("RESULTADO: NAO BATE (recebidos/esperados=" + running + "/" + EXPECTED + ")");
        }
        return bate ? 0 : 1;
    }

    private static String maskFlags(String command) {
        return command.replaceAll("(-D[^\\s=]+)=([^\\s]*)", "$1=***");
    }

    private static String decode(String value) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '%' && i + 2 < value.length()) {
                int hi = Character.digit(value.charAt(i + 1), 16);
                int lo = Character.digit(value.charAt(i + 2), 16);
                if (hi >= 0 && lo >= 0) {
                    out.write((hi << 4) + lo);
                    i += 2;
                    continue;
                }
            }
            if (c == '+') {
                out.write(' ');
                continue;
            }
            int cp = value.codePointAt(i);
            String text = new String(Character.toChars(cp));
            byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
            out.write(bytes, 0, bytes.length);
            i += Character.charCount(cp) - 1;
        }
        return new String(out.toByteArray(), StandardCharsets.UTF_8);
    }
}
