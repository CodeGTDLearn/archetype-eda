import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths

// -----------------------------------------------------------------------------

// BODY-05-PATH-ROOT-VARIABLES.GROOVY ----------------------------------------
// ROOT RULE ------------------------------------------------------------------
// 1. <outputDirectory>/<artifactId> when that folder has a pom.xml;
// 2. otherwise <outputDirectory> when it has a pom.xml;
// 3. otherwise <outputDirectory>/<artifactId>.
// The sentinel artifactId of the partial does not exist as a folder, so rule 2
// keeps the post-processor working on the root of the existing application.

Path outputDirectory = Paths.get(request.outputDirectory)
Path artifactCandidate = outputDirectory.resolve(request.artifactId)
Path projectRootFolder

if (Files.isRegularFile(artifactCandidate.resolve("pom.xml"))) {
    projectRootFolder = artifactCandidate
} else if (Files.isRegularFile(outputDirectory.resolve("pom.xml"))) {
    projectRootFolder = outputDirectory
} else {
    projectRootFolder = artifactCandidate
}
