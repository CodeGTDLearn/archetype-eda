// -----------------------------------------------------------------------------








// SNIPPET-01-ENABLE_JWT_AUTHENTICATION.GROOVY ---------------------------------
// OWNER: the JWT artifacts (authentication package + key pair).
if (enable_jwt_authentication == 'false') {

    log_text += "\nJwt_authentication_folder_path:\n $folderJwtPath\n"
    deleteFolder(folderJwtPath.toFile())

    [
        "${entity_name}AuthenticationRepository.java",
        "${entity_name}UserDetails.java",
        "${entity_name}UserDetailsService.java"
    ].each { String name ->
        Path filePath = srcMainJavaEntityFolder.resolve(name)
        log_text += "\nJwt_entity_file_path:\n $filePath\n"
        deleteFile(filePath.toFile())
    }

    log_text += "\nsrc_main_resources_app_key:\n $filePathAppKey\n"
    deleteFile(filePathAppKey.toFile())

    log_text += "\nsrc_main_resources_app_pub:\n $filePathAppPub\n"
    deleteFile(filePathAppPub.toFile())

    def folderSecurity = filePathAppKey.parent
    if (folderSecurity.toFile().isDirectory() && folderSecurity.toFile().listFiles().length == 0) {
        log_text += "\nsrc_main_resources_security:\n $folderSecurity\n"
        deleteFolder(folderSecurity.toFile())
    }
}
