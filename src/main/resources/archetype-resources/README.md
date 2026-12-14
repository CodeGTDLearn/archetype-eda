<!-- ====================================================
     1. Cabeçalho e Informações Iniciais
======================================================= -->
<h1> 🔐 ${artifactId} WebService Project </h1>
<h2> 1 Description </h2>
<p> ${project_description} </p>

<h2 id="system-design">2 System Design</h2>
<details>
  <p>
    This project is based on the concept of <a href="https://www.devsecops.org/">DevSecOps</a>, which is a set of practices that combines software development (Dev) and security (Sec) teams with IT operations (Ops). 
    The main goal of DevSecOps is to produce secure software faster and more reliably.
    <ul>
      <li><b>Dev:</b>
        <ul>
          <li>Code:
            <ul>
              <li>WebService structure.</li>
              <li>Written in Java and Spring Boot.</li>
            </ul>
          </li>
          <li>CI/CD:
            <ul>
              <li>GitOps</li>
            </ul>
          </li>
        </ul>
      </li>
      <li><b>Sec:</b>
        <ul>
          <li>The security of the project is ensured by the use of secure protocols.</li>
        </ul>
      </li>
      <li><b>Ops:</b>
        <ul>
          <li>Test:
            <ul>
              <li>Units Tests</li>
              <li>Integration Tests</li>
              <li>Contract Tests</li>
              <li>Schema Tests</li>
              <li>Functional Tests</li>
            </ul>
          </li>
          <li>Documentation:
            <ul>
              <li>Swagger</li>
            </ul>
          </li>
          <li>Health Check:
            <ul>
              <li>Graphana</li>
              <li>Spring Actuator</li>
            </ul>
          </li>
          <li>Maintenance CPanel:
            <ul>
              <li>Health Check - Graphana</li>
              <li>DBA Client (Robo3T, MongoCompass, PhpMyAdmin, Adminer)</li>
            </ul>
          </li>
        </ul>
      </li>
    </ul>
  </p>
</details>

<h2 id="technical-specifications">3 Technical Specifications</h2>
<ul>
  #if(${enable_lombok_support} == "true")
    <li>Lombok</li>
  #end
  #if(${enable_git_support} == "true")
    <li>Git Repo: <a href="${git_repo_url}">${git_repo_url}</a></li>
  #end
  #if(${enable_binding_external_properties} == "true")
    <li><a href="#type-safe-binding-configuration-top">Type-Safe Binding Configuration</a></li>
  #end
</ul>
<hr>



#if(${enable_binding_external_properties} == "true")
<!-- ====================================================
     4. Seção: Type-Safe Binding Configuration (Collapse Simples)
======================================================= -->
<details>
  <summary id="type-safe-binding-configuration-top">
    <b>
      🛠️ Type-Safe Binding Configuration <a href="#technical-specifications">[top]</a>
    </b>
  </summary>
  <div>
    <h4> ✅ Strategy based on: </h4>
    <ul>
      <li> Externalized Properties/Configuration Binding </li>
    </ul>
    <h4> 🔄 Binding Types </h4> 
    <ul>
      <li> 🏗️Constructor Binding (Immutable) </li>
      <ul>
        <li> Record-based implementation </li>
        <li> Class-based implementation with final Attributes </li>
      </ul>
      <li> 🔧JavaBean Binding (Mutable) </li>
      <ul>
        <li> Standard class implementation </li>
        <li> Setter-based configuration </li>
      </ul>
    </ul>
    <h4> 🔍 Context Scanning </h4>
    <ul>
      <li> Combined scanning for Constructor and JavaBean Binding: </li> 
      <ul>
        <li> EnableConfigurationProperties  </li> 
        <li> ConfigurationPropertiesScan </li>
      </ul>
      <li> Specialized JavaBean Binding scanning: </li> 
      <ul>
        <li> Stereotype Annotations: Component or Configuration </li> 
      </ul>
    </ul>
    <h4> 📁📄 Supported Filetypes </h4>
    <ul>
      <li> Properties files </li>
      <li> YAML configuration </li>
    </ul>
    <h4> 🎨 Binding Formats </h4>
    <ul>
      <li> Simple properties </li>
      <li> List </li>
      <li> Map </li>
    </ul>
    <h4> ✔️ Validation </h4>
    <ul>
      <li> Spring-Validation integration </li>
    </ul>
  </div>
</details>
<hr>
#end
