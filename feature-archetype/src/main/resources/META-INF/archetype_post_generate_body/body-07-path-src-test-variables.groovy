import java.nio.file.Path

// -----------------------------------------------------------------------------

// BODY-07-PATH-SRC-TEST-VARIABLES.GROOVY ------------------------------------
// PATHS OF src/test ----------------------------------------------------------

Path srcTestJava = projectRootFolder.resolve("src").resolve("test").resolve("java")
Path srcTestJavaBaseFolder = srcTestJava.resolve(project_package)
Path srcTestJavaEntityFolder = srcTestJavaBaseFolder.resolve(entity_folder)

Path srcTestResources = projectRootFolder.resolve("src").resolve("test").resolve("resources")
Path srcTestResourcesEntityFolder = srcTestResources.resolve(project_package).resolve(entity_folder)
