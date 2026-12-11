// -----------------------------------------------------------------------------

// SNIPPET-25-MODULE-CHILD-JOURNAL.GROOVY -------------------------------------
// PARENT JOURNAL -------------------------------------------------------------
// The journal records every file and directory created by the execution, so
// that a failure can undo exactly what was created. An orphan journal (left by
// a previous execution) aborts with MOD-08.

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

/** Appends one entry: kind = file|dir, value = absolute path. */
def void moduleChildJournalAppend(Path journalFile, String kind, String value) {
    if (journalFile == null) return
    journalFile.toFile().append(kind + "=" + value + "\n", 'UTF-8')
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

/** Reads the recorded entries (file= / dir= lines). */
def List<Map> moduleChildJournalRead(Path journalFile) {

    List<Map> entries = []
    if (journalFile == null || !journalFile.toFile().isFile()) return entries

    journalFile.toFile().readLines('UTF-8').each { String line ->
        if (line.startsWith('file=')) {
            entries << [kind: 'file', path: line.substring('file='.length())]
        } else if (line.startsWith('dir=')) {
            entries << [kind: 'dir', path: line.substring('dir='.length())]
        }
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