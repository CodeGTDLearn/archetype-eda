// -----------------------------------------------------------------------------








// SNIPPET-14-ENABLE_DOCKER_SUPPORT.GROOVY -------------------------------------
// OWNER: the whole docker/ folder (deleted when the flag is false).
if (enable_docker_support == 'false') {
    log_text += "\nFOLDER_DOCKER:\n $rootDockerFolder\n"
    deleteFolder(rootDockerFolder.toFile())
}