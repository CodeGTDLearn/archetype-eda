/**
 * Template gate for the PARTIAL archetype.
 *
 * Renders the 4 main models with the real Velocity engine (TemplateRenderer),
 * using the DERIVED models (DeriveSharedTemplates.groovy) instead of the local
 * copies, with Lombok and custom attributes ON and OFF, and proves the 10
 * contract models are present with the shell form and free of configuration
 * and auth pieces.
 *
 * Run from repo root:
 *   groovy src/test/archetype-post-generate/PartialTemplatesTest.groovy
 */
def loader = new GroovyClassLoader(this.class.classLoader)
def renderer = loader.parseClass(new File("src/test/archetype-post-generate/TemplateRenderer.groovy")).newInstance()
def h = loader.parseClass(new File("src/test/archetype-post-generate/PartialHarness.groovy")).newInstance()

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

def builtins = [package: "it.app", packageInPathFormat: "it/app", groupId: "it.app",
                artifactId: "app-clientes", version: "0.0.1-SNAPSHOT"]

def flags = { Map overrides ->
    Map base = [
            entity_name                     : "Produto",
            entity_package_name             : "produto",
            enable_custom_entity_attributes : "true",
            custom_entity_attributes_list   : "Long:id,String:nome",
            custom_entity_attribute_imports : "none",
            contract_enum_definitions       : "none",
            contract_nested_type_definitions: "none",
            enable_lombok_support           : "false"
    ]
    overrides.each { k, v -> base[k] = v }
    return base
}

def template = { String name -> h.derivedTemplate("src/main/java/__entity_package_name__/" + name) }
def render = { String name, Map overrides -> renderer.render(template(name), builtins, flags(overrides)) }

// ---------------------------------------------------------------------------
// 1) The 4 main models exist and render
// ---------------------------------------------------------------------------
def mainTemplates = ["__entity_name__.java", "__entity_name__Controller.java",
                     "__entity_name__Repository.java", "__entity_name__Service.java"]
check("1.1 the 4 main templates exist", mainTemplates.every { template(it).isFile() })
def renderingErrors = []
mainTemplates.each { String name ->
    try {
        render(name, [:])
    } catch (Throwable t) {
        renderingErrors << "${name}: ${t.message}"
    }
}
check("1.2 the 4 main templates render: ${renderingErrors}", renderingErrors.isEmpty())
check("1.3 the partial carries no authentication template",
        !new File(h.TEMPLATES + "/src/main/java/__entity_package_name__/api").exists())
check("1.4 the partial carries no feature config template",
        !new File(h.TEMPLATES + "/src/main/java/__entity_package_name__/config").exists())

// ---------------------------------------------------------------------------
// 2) Custom attributes ON + Lombok OFF
// ---------------------------------------------------------------------------
def entityOff = render("__entity_name__.java", [:])
check("2.1 custom ON renders the technical id", entityOff.contains("private Long produtoId;"))
check("2.2 custom ON renders the business attribute", entityOff.contains("private String nome;"))
check("2.3 Lombok OFF renders explicit accessors",
        entityOff.contains("public String getNome()") &&
                entityOff.contains("public void setNome(String nome)"))
check("2.4 Lombok OFF renders the explicit no-arg constructor",
        entityOff.contains("public Produto()"))
check("2.5 Lombok OFF does not add the Lombok annotations",
        !entityOff.contains("@Data") && !entityOff.contains("import lombok."))
check("2.6 the entity declares the feature package",
        entityOff.contains("package it.app.produto;"))
check("2.7 the controller exposes the feature endpoint",
        render("__entity_name__Controller.java", [:]).contains('@RequestMapping("/api/produtos")'))
check("2.8 the repository binds the entity to JpaRepository",
        render("__entity_name__Repository.java", [:])
                .contains("JpaRepository<Produto, Long>"))
check("2.9 the service exposes save and list",
        render("__entity_name__Service.java", [:]).contains("saveProduto") &&
                render("__entity_name__Service.java", [:]).contains("getAllProdutos"))

// ---------------------------------------------------------------------------
// 3) Lombok ON
// ---------------------------------------------------------------------------
def entityOn = render("__entity_name__.java", [enable_lombok_support: "true"])
check("3.1 Lombok ON adds the annotations",
        entityOn.contains("@Data") && entityOn.contains("@NoArgsConstructor") &&
                entityOn.contains("@AllArgsConstructor"))
check("3.2 Lombok ON imports the Lombok types",
        entityOn.contains("import lombok.Data;"))
check("3.3 Lombok ON does not duplicate the accessors",
        !entityOn.contains("public String getNome()"))

// ---------------------------------------------------------------------------
// 4) Custom attributes OFF
// ---------------------------------------------------------------------------
def entityNoAttrs = render("__entity_name__.java", [enable_custom_entity_attributes: "false"])
check("4.1 custom OFF keeps the technical id", entityNoAttrs.contains("private Long produtoId;"))
check("4.2 custom OFF adds no business field", !entityNoAttrs.contains("private String nome;"))
check("4.3 custom OFF does not invent the shell scaffold",
        !entityNoAttrs.contains("username") && !entityNoAttrs.contains("password"))
check("4.4 custom OFF still renders explicit accessors for the id",
        entityNoAttrs.contains("public Long getProdutoId()"))
def entityTemplateText = template("__entity_name__.java").getText("UTF-8")
check("4.5 the derived entity keeps the partial accessors guard",
        entityTemplateText.contains('#if(${enable_lombok_support} == "false")'))
check("4.6 the derived entity has no authentication block",
        !entityTemplateText.contains("private String username;") &&
                !entityTemplateText.contains("private String password;") &&
                !entityTemplateText.contains('public ${entity_name}(Long ${id_field}, String username, String password)'))

// ---------------------------------------------------------------------------
// 5) Nested objects and enums
// ---------------------------------------------------------------------------
def nestedFlags = [custom_entity_attributes_list: "Long:id,Endereco:endereco,Status:status",
                   contract_nested_type_definitions: "Endereco|logradouro:String,numero:Integer",
                   contract_enum_definitions: "Status:ATIVO|INATIVO"]
def entityNested = render("__entity_name__.java", nestedFlags)
check("5.1 a nested attribute uses the fully qualified type",
        entityNested.contains("private it.app.produto.nested.Endereco endereco;"))
check("5.2 a nested attribute is @Transient",
        entityNested.contains("@Transient") && entityNested.contains("import jakarta.persistence.Transient;"))
check("5.3 an enum attribute keeps the enum type", entityNested.contains("private Status status;"))

def appNested = h.newApplication("app", "it.app")
def nestedRun = h.run(appNested, [
        entity_name                      : "Produto",
        entity_package_name              : "produto",
        enable_custom_entity_attributes  : "true",
        custom_entity_attributes_list    : "Long:id,Endereco:endereco,Status:status",
        contract_nested_type_definitions : "Endereco|logradouro:String,numero:Integer",
        contract_enum_definitions        : "Status:ATIVO|INATIVO"
])
check("5.4 generator-01 emits the enum",
        nestedRun.ok && new File(appNested, "src/main/java/it/app/produto/Status.java").isFile())
def enumFile = new File(appNested, "src/main/java/it/app/produto/Status.java")
check("5.5 the enum carries the contract constants",
        enumFile.isFile() && enumFile.getText("UTF-8").contains("ATIVO") &&
                enumFile.getText("UTF-8").contains("INATIVO"))
check("5.6 generator-02 emits the nested POJO",
        new File(appNested, "src/main/java/it/app/produto/nested/Endereco.java").isFile())
check("5.7 the nested POJO carries the contract field",
        new File(appNested, "src/main/java/it/app/produto/nested/Endereco.java")
                .getText("UTF-8").contains("private String logradouro;"))

// ---------------------------------------------------------------------------
// 6) The 10 contract models
// ---------------------------------------------------------------------------
def contractDir = h.derivedTemplate("src/test/java/__entity_package_name__/contract")
def contractModels = contractDir.listFiles()?.findAll { it.isFile() && it.name.endsWith(".java") } ?: []
check("6.1 the 10 contract models are present: ${contractModels.size()}", contractModels.size() == 10)
def wrongPackage = contractModels.findAll { File f ->
    !f.getText("UTF-8").contains('package ${package}.${entity_package_name}.contract;')
}.collect { it.name }
check("6.2 every contract model declares the functional package: ${wrongPackage}", wrongPackage.isEmpty())
check("6.3 ContractJson uses the shell form to resolve contract.json",
        new File(contractDir, "ContractJson.java").getText("UTF-8")
                .contains("ContractJson.class.getPackageName().replace('.', '/')"))
check("6.4 ContractKeys carries the entity name placeholder",
        new File(contractDir, "ContractKeys.java").getText("UTF-8").contains('"${entity_name}"'))
check("6.5 the contract models carry no configuration or auth test",
        contractModels.every { !it.getText("UTF-8").contains("AuthenticationController") })

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
