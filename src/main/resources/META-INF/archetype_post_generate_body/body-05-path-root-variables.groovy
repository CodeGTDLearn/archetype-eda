import java.nio.file.Path
import java.nio.file.Paths

// -----------------------------------------------------------------------------






// BODY-05-PATH-ROOT-VARIABLES.GROOVY ----------------------------------------

Path projectRootFolder = Paths.get(request.outputDirectory, request.artifactId)

Path rootGitFolder = projectRootFolder.resolve("git_temp")
Path rootDockerFolder = projectRootFolder.resolve("docker")

Path rootGitIgnoreFile = projectRootFolder.resolve("gitignore")