// -----------------------------------------------------------------------------

// SNIPPET-25-MODULE-CHILD-JOURNAL.GROOVY -------------------------------------
// PARENT JOURNAL -------------------------------------------------------------
// The journal records every file and directory created by the execution, so
// that a failure can undo exactly what was created. Each entry carries the
// TARGET, the ACTION, the SHA-256 of the content and the RESULT (`created`,
// `removed`, `rolled-back`); an orphan journal aborts with MOD-08.

def Map moduleChildOpenJournal(Path journalFile, String owner) {

    if (journalFile == null) {
        abortModule('MOD-08', 'journal sem projeto pai')
    }

    if (journalFile.toFile().exists()) {
        abortModule('MOD-08', journalFile.toString())
    }

    journalFile.toFile().parentFile.mkdirs()
    journalFile.toFile().setText("state=open\nowner=" + owner + "\n", 'UTF-8')
    return [path: journalFile, owner: owner]
}

/** SHA-256 of a file, or '-' when the path is not a file. */
def String moduleChildFileHash(Path file) {
    if (file == null || !file.toFile().isFile()) return '-'
    def digest = java.security.MessageDigest.getInstance('SHA-256')
    digest.update(file.toFile().bytes)
    return digest.digest().encodeHex().toString()
}

/**
 * Appends one entry: kind = file|dir, value = absolute path, hash of the
 * content (or '-') and the result (`created`, `removed`, ...).
 */
def void moduleChildJournalAppend(Path journalFile, String kind, String value,
                                  String hash, String result) {
    if (journalFile == null) return
    String entryHash = (hash == null || hash.trim().isEmpty()) ? '-' : hash.trim()
    String entryResult = (result == null || result.trim().isEmpty()) ? 'created' : result.trim()
    journalFile.toFile().append(kind + "=" + value +
            "|hash=" + entryHash +
            "|result=" + entryResult + "\n", 'UTF-8')
}

/**
 * Replaces the entry of `path` with the final content hash and result (e.g.
 * a copied file that was rewritten afterwards). No-op when the entry is
 * absent.
 */
def void moduleChildJournalUpdate(Path journalFile, String path, String hash, String result) {
    if (journalFile == null || !journalFile.toFile().isFile()) return

    List<String> lines = journalFile.toFile().readLines('UTF-8')
    int position = -1
    for (int index = 0; index < lines.size(); index++) {
        if (lines[index].startsWith('file=' + path + '|')) {
            position = index
        }
    }
    if (position < 0) return

    String entryHash = (hash == null || hash.trim().isEmpty()) ? '-' : hash.trim()
    String entryResult = (result == null || result.trim().isEmpty()) ? 'created' : result.trim()
    lines[position] = 'file=' + path + '|hash=' + entryHash + '|result=' + entryResult
    journalFile.toFile().setText(lines.join("\n") + "\n", 'UTF-8')
}


/** Rewrites the state line (open -> done|rolled-back). */
def void moduleChildJournalState(Path journalFile, String state) {
    if (journalFile == null || !journalFile.toFile().isFile()) return

    List<String> lines = journalFile.toFile().readLines('UTF-8')
    List<String> rewritten = lines.collect { String line ->
        line.startsWith('state=') ? "state=" + state : line
    }
    journalFile.toFile().setText(rewritten.join("\n") + "\n", 'UTF-8')
}

/** Reads the recorded entries (file= / dir= lines with hash/result fields). */
def List<Map> moduleChildJournalRead(Path journalFile) {

    List<Map> entries = []
    if (journalFile == null || !journalFile.toFile().isFile()) return entries

    journalFile.toFile().readLines('UTF-8').each { String line ->
        String kind = null
        if (line.startsWith('file=')) kind = 'file'
        else if (line.startsWith('dir=')) kind = 'dir'
        if (kind == null) return

        String body = line.substring(kind.length() + 1)
        List<String> parts = body.split('\\|').toList()
        String path = parts[0]
        String hash = '-'
        String result = 'unknown'
        parts.drop(1).each { String part ->
            if (part.startsWith('hash=')) hash = part.substring('hash='.length())
            if (part.startsWith('result=')) result = part.substring('result='.length())
        }
        entries << [kind: kind, path: path, hash: hash, result: result]
    }
    return entries
}

/** Deletes the recorded files (reverse order) and the empty directories. */
def void moduleChildRollback(Path journalFile) {

    List<Map> entries = moduleChildJournalRead(journalFile)
    entries.findAll { it.kind == 'file' }.reverseEach { Map entry ->
        File file = new File(entry.path.toString())
        if (file.isFile()) file.delete()
    }
    entries.findAll { it.kind == 'dir' }.reverseEach { Map entry ->
        File dir = new File(entry.path.toString())
        if (dir.isDirectory() && dir.listFiles() != null && dir.listFiles().length == 0) {
            dir.delete()
        }
    }
    moduleChildJournalState(journalFile, 'rolled-back')
}