import java.nio.file.Path

// -----------------------------------------------------------------------------






// BODY-07-PATH-SRC-TEST-VARIABLES.GROOVY ------------------------------------

// BODY-PATH-SRC-TEST-JAVA ------------------------------------------------
Path srcTestJava = projectRootFolder.resolve("src").resolve("test").resolve("java")

Path srcTestJavaConfigPropertiesFolder = srcTestJava
        .resolve(project_package)
        .resolve(config_folder)
        .resolve(properties_folder)

Path srcTestJavaConfigPropertiesListFolder = srcTestJavaConfigPropertiesFolder.resolve(list_properties_folder)
Path srcTestJavaConfigPropertiesMapFolder = srcTestJavaConfigPropertiesFolder.resolve(map_properties_folder)

// BODY-PATH-SRC-TEST-RESOURCES -------------------------------------------
Path srcTestResources = projectRootFolder.resolve("src").resolve("test").resolve("resources")
Path srcTestResourcesPropertiesFolder = srcTestResources.resolve(properties_folder)
