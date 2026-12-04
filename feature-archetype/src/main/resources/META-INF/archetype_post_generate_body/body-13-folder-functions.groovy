import java.nio.file.Path

// -----------------------------------------------------------------------------

// BODY-13-FOLDER-FUNCTIONS.GROOVY -------------------------------------------
// FOLDER HELPERS --------------------------------------------------------------
// The helpers act and RETURN the outcome; the report is written by the
// generators and snippets that call them.

def deleteFolder(File pathToFolder) {

    if (pathToFolder.isDirectory()) {
        pathToFolder.listFiles().each { file ->
            if (file.isDirectory()) deleteFolder(file) else file.delete()
        }
    }

    return pathToFolder.delete()
}


def renameFolder(File pathToFolder, String newName) {

    if (!pathToFolder.isDirectory()) return false

    def newFolderPath = pathToFolder.parentFile.toPath().resolve(newName)

    if (newFolderPath.toFile().exists()) return false

    return pathToFolder.renameTo(newFolderPath.toFile())
}


/**
 * Deletes recursively every file with the given extension.
 * @param pathToFiles root folder
 * @param extension suffix, for example ".json"
 * @return number of removed files
 */
def deleteFilesByExtensionRecursivelyFromFolder(Path pathToFiles, String extension) {

    def currentFolder = pathToFiles.toFile()

    if (!currentFolder.exists()) return 0

    int removed = 0

    currentFolder.eachFile { file ->
        if (file.isFile() && file.name.endsWith(extension)) {
            if (file.delete()) removed++
        }
    }

    currentFolder.eachDir { subDir ->
        removed += deleteFilesByExtensionRecursivelyFromFolder(subDir.toPath(), extension)
    }

    return removed
}
