import java.nio.file.Path
import java.nio.file.Paths

// -----------------------------------------------------------------------------






// BODY-06-PATH-SRC-MAIN-VARIABLES.GROOVY ------------------------------------

// BODY-PATH-SRC-MAIN-JAVA ------------------------------------------------
Path srcMainJava = projectRootFolder.resolve("src").resolve("main").resolve("java")

Path srcMainJavaBaseFolder = srcMainJava.resolve(project_package)
Path srcMainJavaConfigFolder = srcMainJavaBaseFolder.resolve(config_folder)
Path srcMainJavaEntityFolder = srcMainJavaBaseFolder.resolve(entity_folder)

Path srcMainJavaConfigPropertiesFolder = srcMainJavaConfigFolder.resolve(properties_folder)
Path srcMainJavaConfigPropertiesListFolder = srcMainJavaConfigPropertiesFolder.resolve(list_properties_folder)
Path srcMainJavaConfigPropertiesMapFolder = srcMainJavaConfigPropertiesFolder.resolve(map_properties_folder)

// BODY-PATH-SRC-MAIN-RESOURCES -------------------------------------------
Path srcMainResources = projectRootFolder.resolve("src").resolve("main").resolve("resources")
Path srcMainResourcesProperties = srcMainResources.resolve(properties_folder)
