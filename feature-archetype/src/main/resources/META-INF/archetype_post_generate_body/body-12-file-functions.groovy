// -----------------------------------------------------------------------------

// BODY-12-FILE-FUNCTIONS.GROOVY ---------------------------------------------
// FILE HELPERS ----------------------------------------------------------------
// The helpers act and RETURN the outcome; the report is written by the
// generators and snippets that call them.

def deleteFile(File pathToFile) {

    boolean deleted = pathToFile.isFile() && pathToFile.delete()

    return deleted
}


def renameFile(File pathToFile, String newName) {

    def newFile = new File(pathToFile.getParent(), newName)

    if (newFile.absoluteFile == pathToFile.absoluteFile) return true

    if (!pathToFile.exists() || !pathToFile.isFile()) return false

    if (newFile.exists()) return false

    return pathToFile.renameTo(newFile)
}


def copyFile(File sourceFile, File destinationFolder) {

    if (!sourceFile.exists() || !sourceFile.isFile()) return null

    if (!destinationFolder.exists()) {
        destinationFolder.mkdirs()
    }

    def destinationFile = new File(destinationFolder, sourceFile.getName())

    try {
        destinationFile << sourceFile.bytes
    } catch (Exception e) {
        return null
    }

    return destinationFile
}
