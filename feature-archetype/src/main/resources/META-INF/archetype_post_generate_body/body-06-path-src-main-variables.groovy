import java.nio.file.Path
import java.nio.file.Paths

// -----------------------------------------------------------------------------

// BODY-06-PATH-SRC-MAIN-VARIABLES.GROOVY ------------------------------------
// PATHS OF src/main ----------------------------------------------------------

Path srcMainJava = projectRootFolder.resolve("src").resolve("main").resolve("java")
Path srcMainJavaBaseFolder = srcMainJava.resolve(project_package)
Path srcMainJavaEntityFolder = srcMainJavaBaseFolder.resolve(entity_folder)

Path srcMainResources = projectRootFolder.resolve("src").resolve("main").resolve("resources")
