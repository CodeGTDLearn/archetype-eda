# Implementation Plan: Remoção do Mecanismo de Autenticação JWT do Archetype

**Branch**: `024-remover-mecanismo-autenticacao-jwt` | **Date**: 2026-12-08 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/024-remover-mecanismo-autenticacao-jwt/spec.md`

## Summary

Remover o mecanismo opcional de autenticação JWT do archetype, incluindo a flag, o fileset das chaves, os fragmentos do pós-processador, as classes Java de autenticação, o par de chaves, os blocos de configuração e as dependências de segurança. O exemplo administrativo (`AdminCredentials` e `admin_credentials.*`) permanece porque outra fixture o usa como tipo. A remoção é organizada em seis fases de verificação: a Fase 1 é o MVP, as fases intermediárias têm fatias de verificação próprias e o build completo fecha na Fase 6. Os números finais são 34 flags, 17 filesets, 61 fragmentos, 108 templates e 45 suítes, mantendo 26 fixtures e 29 arquivos do procedimento empacotado.

### Atores

- **Mantenedor do archetype**: decide o escopo, remove os artefatos e atualiza as guardas.
- **Operador/agente**: executa o procedimento e gera módulos sem JWT.
- **Desenvolvedor do módulo**: recebe um módulo sem classes, chaves ou configuração de JWT.
- **CI**: valida contadores, fixtures e o JAR instalado.

## Technical Context

**Language/Version**: Java 17 na constitution; JDK 21 no CI; Groovy 4.0.28; recursos Markdown e JSON. Fontes: `.specify/memory/constitution.md`, `pom.xml`, `.github/workflows/ci.yml`, `specs/017-recompose-procedure-files/plan.md`.

**Primary Dependencies**: Maven Archetype Plugin 3.4.1; `archetype-packaging` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; Groovy 4.0.28; `groovy-json` 4.0.28; JUnit 4.13.2 em escopo de teste; Velocity 2.4.1 em escopo de teste. Fonte: `pom.xml`.

**Storage**: sistema de arquivos e JAR; sem banco de dados para o artefato. Fonte: `README.md`, `specs/017-recompose-procedure-files/plan.md`, `spec.md`.

**Testing**: 46 suítes atuais, com alvo de 45 após a remoção; 26 fixtures de integração; runner Groovy na fase `test`; quatro comandos de aceite. Fontes: `src/test/groovy/run-archetype-post-generate-tests.groovy`, `pom.xml`, `.github/workflows/ci.yml`, `spec.md`.

**Target Platform**: JAR consumido por agentes e operadores; Windows e POSIX; CI em `windows-latest` com JDK 21; projetos gerados compatíveis com Spring Boot 4.0.0. Fontes: `.github/workflows/ci.yml`, `specs/017-recompose-procedure-files/plan.md`, `README.md`, `spec.md`.

**Project Type**: Maven archetype e promptware. Fontes: `pom.xml`, `README.md`, `specs/017-recompose-procedure-files/plan.md`.

**Performance Goals**: nenhuma meta própria; a feature não introduz meta de performance. Fonte: `specs/017-recompose-procedure-files/plan.md`.

**Constraints**: 34 flags, 17 filesets, 61 fragmentos, 108 templates e 45 suítes; manter 26 fixtures, 29 arquivos do procedimento, `AdminCredentials` e `admin_credentials.*`; não emendar a constitution; não adicionar capacidade; fases são fatias de verificação e o build completo fecha na Fase 6; a flag removida é ignorada; manter compatibilidade com Spring Boot 4.0.0; não tocar em SQL de demonstração, secrets de Docker não-JWT, roadmap, seção histórica do README, specs antigas ou grafo gerado. Fontes: `spec.md`, `.specify/memory/constitution.md`.

**Scale/Scope**: 6 fases; remoção do JWT do artefato e do módulo gerado; 45 suítes e 26 fixtures no fechamento. Fonte: `spec.md`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Como o plano se relaciona | Status |
|---|---|---|
| I. Modularidade por Chave de Ativação | A feature remove uma capacidade opcional inteira; não adiciona capacidade incondicional. As demais flags permanecem. | ✅ PASS |
| II. Convenção Fixa de Nomenclatura | As remoções preservam os prefixos e sufixos; o fileset é renumerado para manter a sequência contígua. | ✅ PASS |
| III. Pacote por Funcionalidade | Remove o pacote de autenticação do módulo gerado; não reorganiza os pacotes restantes. | ✅ PASS |
| IV. Binding Duplo de Configuração Externalizada | Nenhuma propriedade de configuração externalizada é criada ou alterada; o exemplo administrativo permanece. | ✅ PASS |
| V. Credenciais Nunca Entram no Repositório | A remoção elimina a chave privada JWT estática do template; os placeholders administrativos continuam sem segredo real. | ✅ PASS |
| VI. Validar Antes de Culpar o Código | A verificação final exige `mvn -B clean install` antes da checagem opt-in do JAR. | ✅ PASS |

**Technology Stack & Constraints**: a constitution cita Spring Security com OAuth2 Resource Server para JWT como parte da stack; a spec registrou a remoção como exceção consciente, sem emenda. O conflito está justificado no Complexity Tracking.

**Reavaliação pós-desenho**: após `research.md`, `data-model.md`, `contracts/` e `quickstart.md`, os seis princípios continuam atendidos; a única exceção é a cláusula de stack, já registrada.

## Project Structure

### Documentation (this feature)

```text
specs/024-remover-mecanismo-autenticacao-jwt/
├── plan.md              # Este arquivo
├── research.md          # Fase 0: decisões técnicas
├── data-model.md        # Fase 1: entidades, invariantes e validações
├── quickstart.md        # Fase 1: roteiro de validação
├── contracts/
│   └── removal-contract.md   # Contrato observável da remoção
├── checklists/
│   └── requirements.md  # Checklist da spec
└── spec.md              # Especificação da feature
```

`tasks.md` não é criado por este comando; pertence ao `/speckit.tasks`.

### Source Code (repository root)

```text
src/
├── main/
│   ├── groovy/
│   │   └── ArchetypePostGenerateComposer.groovy
│   └── resources/
│       ├── META-INF/
│       │   ├── maven/
│       │   │   ├── archetype-metadata.xml
│       │   │   ├── archetype_metadata_required_properties/
│       │   │   └── archetype_metadata_filesets/
│       │   ├── archetype_post_generate_body/
│       │   ├── archetype_post_generate_variables/
│       │   ├── archetype_post_generate_generators/
│       │   └── archetype_post_generate_snippets/
│       ├── archetype-resources/
│       │   ├── pom.xml
│       │   ├── README.md
│       │   ├── docker/
│       │   └── src/
│       │       ├── main/java/__entity_package_name__/
│       │       ├── main/resources/
│       │       └── test/
│       └── llm-maven-flags-inference/
└── test/
    ├── archetype-post-generate/
    ├── groovy/run-archetype-post-generate-tests.groovy
    └── resources/projects/
```

**Structure Decision**: manter a árvore existente de archetype Maven; a feature não cria uma nova árvore de produção. As mudanças ficam em remoções no catálogo, nos fragmentos, nos templates e nos testes, com atualização da documentação e do procedimento empacotado.

## Complexity Tracking

| Violation | Why Needed | Simpler Alternative Rejected Because |
|---|---|---|
| A constitution cita Spring Security com OAuth2 Resource Server para JWT na stack, e a feature remove o JWT sem emenda. | A spec tratou a remoção como capacidade opcional e registrou a exceção consciente. | Emendar a constitution adicionaria um ciclo de governança não solicitado e ampliaria o escopo da feature. |

## Faseamento

FASEAMENTO: DETECTADO (6 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Retirar o JWT do módulo gerado | US1 | P1 | — | Sem testes novos; inspeção da árvore gerada |
| Fase 2 | Retirar o JWT do catálogo e do empacotamento | US2 | P2 | — | Sem testes novos; contagem do catálogo |
| Fase 3 | Retirar o JWT do pós-processador | US3 | P3 | — | Sem testes novos; inspeção do script composto |
| Fase 4 | Retirar o JWT das guardas e fixtures | US4 | P4 | Fase 1, Fase 2, Fase 3 | Atualizar suítes existentes; 45 suítes e 26 fixtures |
| Fase 5 | Atualizar documentação e procedimento | US5 | P5 | Fase 1, Fase 2, Fase 3, Fase 4 | Sem testes novos; executar as duas suítes de documentação |
| Fase 6 | Provar a ausência e a saúde do build | US6 | P6 | Fase 1, Fase 2, Fase 3, Fase 4, Fase 5 | Sem testes novos; executar a bateria de quatro comandos |

**Regras do faseamento**:
- A Fase 1 é o MVP: a menor fatia que entrega valor de ponta a ponta.
- As seis fases são fatias de verificação; o build completo fecha na Fase 6 e as fases intermediárias podem não ter o build completo verde.
- A flag removida é ignorada; a geração continua sem JWT.
- Não há emenda à constitution; a exceção é registrada no Complexity Tracking.
- Nenhuma fase cria capacidade nova; a ordem é a da tabela.

## Plano por fase

### Fase 1 — Retirar o JWT do módulo gerado (US1, P1)

**Objetivo**: o módulo gerado deixa de nascer com autenticação JWT.

**Entra**:
- Remover o pacote `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/authentication/` (7 classes: `SecurityConfig`, `JwtService`, `AuthenticationController`, `AuthenticationService`, `UserDetailsService`, `UserDetails`, `AuthenticationRepository`).
- Remover `src/main/resources/archetype-resources/src/main/resources/security/appJwt.key` e `appJwt.pub`.
- Remover `AuthenticationCredentials.java`; manter `AdminCredentials.java`.
- Remover `application_keys.properties/.yml` e `authentication_credentials.properties/.yml`; manter `admin_credentials.properties/.yml`.
- Remover os blocos JWT de `application.properties`, `application.yml`, das versões de teste e as dependências de segurança do `pom.xml` do módulo.
- Ajustar o teste `full` e a fixture para o cenário sem JWT.

**Sai**: a flag no catálogo, o fileset das chaves, os contadores, as guardas e a documentação ficam para as fases seguintes.

**Verificação**: gerar um módulo com a fixture `full` sem JWT e inspecionar a árvore; não deve haver pasta de autenticação, par de chaves, configuração de token ou dependência de segurança; `AdminCredentials` e `admin_credentials.*` devem permanecer.

**Depende de**: —. **Testes**: sem testes novos; inspeção da árvore.

### Fase 2 — Retirar o JWT do catálogo e do empacotamento (US2, P2)

**Objetivo**: o catálogo e o JAR deixam de anunciar a flag e o fileset de JWT.

**Entra**:
- Remover `property-03-enable_jwt_authentication.xml` e a entidade/referência no `archetype-metadata.xml`.
- Remover `fileset-15-enable_jwt_authentication.xml`; renumerar `16→15`, `17→16`, `18→17` e atualizar as entidades e referências do agregador.
- Atualizar os contadores para 34 flags e 17 filesets.

**Sai**: o pós-processador, as guardas, as fixtures e a documentação.

**Verificação**: o catálogo gerado tem 34 flags e 17 filesets; nenhuma entidade cita JWT; a sequência de filesets está contígua; não há include morto nem entidade órfã.

**Depende de**: —. **Testes**: sem testes novos; contagem e inspeção do catálogo.

### Fase 3 — Retirar o JWT do pós-processador (US3, P3)

**Objetivo**: o script composto deixa de conter os fragmentos de JWT.

**Entra**:
- Remover `body-09-path-security-variables.groovy`, `variables-03-enable_jwt_authentication.groovy` e `snippet-01-enable_jwt_authentication.groovy`.
- Remover a entrada de `body-09` de `SECTIONS` e de `BODY_FILES`.
- Remover os marcadores de JWT das listas de composição e do harness.

**Sai**: as guardas, as fixtures e a documentação.

**Verificação**: o pós-processador tem 61 fragmentos; o script composto não contém marcadores de JWT; o build de `process-resources` produz um script válido.

**Depende de**: —. **Testes**: sem testes novos; inspeção do script composto.

### Fase 4 — Retirar o JWT das guardas e fixtures (US4, P4)

**Objetivo**: a malha de testes e as fixtures deixam de exigir JWT.

**Entra**:
- Remover `SnippetAuthenticationTest.groovy` e sua entrada no runner.
- Ajustar `BodyVariablesTest`, `ComposerTest`, `PostProcessorPipelineTest`, `SnippetAbsentPropertyTest`, `TemplateFlagConsistencyTest`, `TemplateGuardSemanticsTest`, `TemplateResourceContractTest`, `ConfigImportConsistencyTest`, `FilesetConsistencyTest`, `BuildArtifactsTest`, `MetadataContractTest`, `ReadmeConsistencyTest`, `FixturesMatrixTest`.
- Ajustar `full/archetype.properties`, `full/verify.groovy`, as 20 fixtures com `enable_jwt_authentication=false` e o índice `projects/README.md`.

**Sai**: a documentação e o procedimento.

**Verificação**: a malha tem 45 suítes; a suíte de JWT não existe; a matriz tem 26 fixtures e `full` está sem JWT; os contadores 34/17/61 permanecem coerentes. A bateria completa fica para a Fase 6.

**Depende de**: Fase 1, Fase 2, Fase 3. **Testes**: atualizar suítes existentes; sem testes novos.

### Fase 5 — Atualizar documentação e procedimento (US5, P5)

**Objetivo**: o README e o exemplo do procedimento não descrevem mais o mecanismo JWT.

**Entra**:
- Atualizar as contagens do README para 34 flags, 17 filesets e 61 fragmentos; remover as menções ao mecanismo atual.
- Trocar o exemplo de contrato do procedimento por uma flag existente.
- Manter intactos o roadmap, a seção histórica, as specs antigas e o grafo gerado.

**Sai**: a prova final.

**Verificação**: `ReadmeConsistencyTest` e `ProcedureContractTest` passam; a busca por termos de JWT no escopo atual fica vazia; o procedimento mantém 29 arquivos.

**Depende de**: Fase 1, Fase 2, Fase 3, Fase 4. **Testes**: sem testes novos; executar as duas suítes de documentação.

### Fase 6 — Provar a ausência e a saúde do build (US6, P6)

**Objetivo**: comprovar que o artefato e o módulo não têm JWT e que todo o build permanece saudável.

**Entra**:
- Executar `mvn -B clean test`.
- Executar `mvn -B clean install "-Darchetype.test.skip=true"`.
- Executar `mvn -B clean integration-test`.
- Executar `mvn -B test "-Deda.verify.installed.jar=true"`.
- Buscar termos de JWT e conferir os contadores 34/17/61/108/45.

**Sai**: não há; a entrega é final.

**Verificação**: os quatro comandos passam; zero referências operacionais a JWT; os contadores conferem; o JAR instalado não contém os artefatos removidos.

**Depende de**: Fase 1, Fase 2, Fase 3, Fase 4, Fase 5. **Testes**: sem testes novos; bateria completa.

## Riscos e mitigação

- **A `full` é a única fixture com JWT ligado**: ajustar a fixture e a verificação na Fase 1; validar na Fase 4 e na Fase 6.
- **`AdminCredentials` é usado como tipo por `custom-attributes`**: não remover a classe nem `admin_credentials.*`; validar a fixture na Fase 4.
- **Renumeração de filesets**: atualizar arquivos, entidades e referências juntos; a Fase 2 valida a contiguidade.
- **Pasta `protected_properties` não pode ficar vazia**: manter o par administrativo.
- **`application_keys.*` e `authentication_credentials.*` são exclusivos do JWT**: remover os quatro arquivos e não deixar imports ou referências.
- **Quatro comandos de aceite são caros**: executar na Fase 6, na ordem do CI; a checagem opt-in depende do install.
- **CI em Windows**: os caminhos e comandos devem funcionar no PowerShell e no runner.
- **Documentação histórica e roadmap**: não reescrever; a busca de JWT é limitada ao escopo atual.

## Critérios de aceite

- 34 flags, 17 filesets, 61 fragmentos, 108 templates e 45 suítes.
- 26 fixtures e 29 arquivos do procedimento preservados.
- `AdminCredentials` e `admin_credentials.*` preservados.
- Zero referências operacionais a JWT no escopo atual.
- Zero include morto, entidade órfã de catálogo ou marcador órfão de teste.
- Os quatro comandos de aceite passam.
- Nenhuma emenda à constitution; a exceção de stack está registrada no Complexity Tracking.

## Referências

- `specs/024-remover-mecanismo-autenticacao-jwt/spec.md`
- `specs/024-remover-mecanismo-autenticacao-jwt/_gen/speckit-gen-plan.md`
- `specs/024-remover-mecanismo-autenticacao-jwt/_gen/speckit-gen-specify.md`
- `.specify/memory/constitution.md`
- `specs/017-recompose-procedure-files/plan.md`
- `README.md`
- `pom.xml`
- `.github/workflows/ci.yml`
