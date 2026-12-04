import java.nio.file.Path

/**
 * Unit test for snippet-01-enable_jwt_authentication.groovy.
 * JWTs off -> the 4 generic pieces, the 3 entity-bound pieces and the key pair are deleted.
 * JWTs on  -> nothing is touched.
 */
def h = new GroovyClassLoader(this.class.classLoader)
        .parseClass(new File("src/test/archetype-post-generate/PostProcessorHarness.groovy")).newInstance()

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

def genericAuth = [
        "src/main/java/it/pkg/config/authentication/AuthenticationController.java",
        "src/main/java/it/pkg/config/authentication/AuthenticationService.java",
        "src/main/java/it/pkg/config/authentication/JwtService.java",
        "src/main/java/it/pkg/config/authentication/SecurityConfig.java"
]
def entityAuth = [
        "src/main/java/it/pkg/myentity/MyEntityAuthenticationRepository.java",
        "src/main/java/it/pkg/myentity/MyEntityUserDetails.java",
        "src/main/java/it/pkg/myentity/MyEntityUserDetailsService.java"
]
def allAuth = genericAuth + entityAuth

def seed = { File root ->
    allAuth.each { h.seed(root, it, "class X {}") }
    h.seed(root, "src/main/resources/security/appJwt.key", "PRIVATE")
    h.seed(root, "src/main/resources/security/appJwt.pub", "PUBLIC")
}

def root = File.createTempDir("snippet-auth-", "")
root.deleteOnExit()
seed(root)

def logOff = h.run(root, [enable_jwt_authentication: "false"], "snippet-01-enable_jwt_authentication.groovy")
check("1.1 jwt=false deletes the generic authentication folder",
        !new File(root, "src/main/java/it/pkg/config/authentication").exists())
check("1.2 jwt=false deletes the 3 entity-bound authentication files",
        entityAuth.every { !new File(root, it).exists() })
check("1.3 jwt=false deletes appJwt.key", !new File(root, "src/main/resources/security/appJwt.key").exists())
check("1.4 jwt=false deletes appJwt.pub", !new File(root, "src/main/resources/security/appJwt.pub").exists())
check("1.5 jwt=false deletes the empty security folder", !new File(root, "src/main/resources/security").exists())
check("1.6 jwt=false reports the key path in the log", logOff.contains("src_main_resources_app_key"))
check("1.7 jwt=false reports the pub path in the log", logOff.contains("src_main_resources_app_pub"))

def root2 = File.createTempDir("snippet-auth-on-", "")
root2.deleteOnExit()
seed(root2)
h.run(root2, [enable_jwt_authentication: "true"], "snippet-01-enable_jwt_authentication.groovy")
check("2.1 jwt=true keeps the 4 generic pieces", genericAuth.every { new File(root2, it).isFile() })
check("2.2 jwt=true keeps the 3 entity-bound pieces", entityAuth.every { new File(root2, it).isFile() })
check("2.3 jwt=true keeps appJwt.key", new File(root2, "src/main/resources/security/appJwt.key").isFile())
check("2.4 jwt=true keeps appJwt.pub", new File(root2, "src/main/resources/security/appJwt.pub").isFile())

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
