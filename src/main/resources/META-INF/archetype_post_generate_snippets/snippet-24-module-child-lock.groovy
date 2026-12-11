// -----------------------------------------------------------------------------

// SNIPPET-24-MODULE-CHILD-LOCK.GROOVY ----------------------------------------
// PARENT LOCK ----------------------------------------------------------------
// The lock lives in the parent project and belongs to the execution that
// created it. A pre-existing lock aborts with MOD-07; only the owner removes
// it (MOD-08 when the content is foreign).

def Map moduleChildAcquireLock(Path lockFile, String owner) {

    if (lockFile == null) {
        abortModule('MOD-07', 'lock sem projeto pai')
    }

    if (lockFile.toFile().exists()) {
        String existing = lockFile.toFile().getText('UTF-8')
        if (!existing.startsWith("owner=" + owner)) {
            abortModule('MOD-07', lockFile.toString())
        }
    }

    lockFile.toFile().parentFile.mkdirs()
    lockFile.toFile().setText("owner=" + owner + "\ncreatedAt=" + new Date() + "\n", 'UTF-8')
    return [path: lockFile, owner: owner]
}

/**
 * Removes the lock only when it belongs to `owner`. Returns true when the
 * lock is gone (removed now or already absent).
 */
def boolean moduleChildReleaseLock(Path lockFile, String owner) {

    if (lockFile == null || !lockFile.toFile().isFile()) return true

    String existing = lockFile.toFile().getText('UTF-8')
    if (!existing.startsWith("owner=" + owner)) {
        return false
    }
    return lockFile.toFile().delete()
}