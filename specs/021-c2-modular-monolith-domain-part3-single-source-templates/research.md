# Research: Fonte Única dos Modelos entre Shell e Parcial

**Feature**: `021-c2-modular-monolith-domain-part3-single-source-templates`
**Date**: 2026-12-05
**Plan**: [plan.md](./plan.md)
**Status**: completo — 0 `NEEDS CLARIFICATION` em aberto.

## Contexto

A Fase 3 do roadmap elimina as 14 cópias locais dos modelos (templates: textos usados como molde para gerar arquivos) que o parcial (archetype parcial: gerador que acrescenta uma funcionalidade a uma aplicação já existente) mantém. A origem única é a árvore `src/main/resources/archetype-resources/` do shell (estrutura inicial comum da aplicação). O parcial passa a derivar os 14 modelos dessa origem, copiando 13 byte a byte (comparação exata, caractere por caractere) e transformando somente a entidade (representação de um conceito do negócio que vira cadastro).

As decisões abaixo vêm da spec 021, da constitution v1.0.0, do `pom.xml`, do `feature-archetype/pom.xml`, do CI, do README, dos portões e do arnês existentes e da inspeção byte a byte dos modelos do shell e do parcial. O gen do Specify está em [`_gen/speckit-gen-specify.md`](./_gen/speckit-gen-specify.md) e é a fonte das decisões herdadas.

## D1 — Derivação em tempo de build, não em tempo de geração

### Contexto

O parcial precisa dos 14 modelos no JAR, mas não pode depender de uma cópia manual. Há três momentos possíveis para derivar: no build do parcial (antes do empacotamento), na geração do parcial (pós-processador) ou em tempo de execução da aplicação gerada.

### Decisão

Derivar no build do parcial, na fase `generate-resources` do Maven, antes da cópia de recursos e do empacotamento. O script `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy` lê a árvore do shell e escreve os 14 modelos em `target/generated-resources/archetype-resources/`. Esse diretório é declarado como recurso e copiado para `target/classes/archetype-resources/`, que é o conteúdo levado ao JAR.

### Por que

- O JAR do parcial já nasce com os 14 modelos; a geração não precisa de etapa manual.
- A derivação roda uma vez por build, não uma vez por geração.
- O pós-processador continua focado em ajustar a aplicação; ele não vira responsável por copiar modelos.
- A origem do shell está no mesmo repositório; o build do parcial pode ler a árvore sem depender do JAR do shell.
- O build do shell não muda; a derivação é exclusiva do parcial.

### Alternativas descartadas

- **Derivar no pós-processador**: repetiria o trabalho a cada geração, misturaria responsabilidades e poderia deixar o artefato sem os modelos.
- **Links simbólicos ou pasta compartilhada**: não são confiáveis no Windows e criam acoplamento de sistema de arquivos.
- **Copiar no `prepare-package`**: chegaria tarde para a cópia de recursos e para a inspeção do `target/classes`.
- **Depender do JAR do shell em tempo de geração**: quebraria a independência do artefato e a ordem shell → parcial.

### Consequências

- O build do parcial ganha uma execução a mais do `groovy-maven-plugin`.
- O `target/generated-resources` precisa ser limpo antes de cada derivação para não deixar modelo antigo.
- A inspeção do JAR passa a ser uma verificação de aceite.

## D2 — Os 14 modelos e a matriz de identidade

### Contexto

O parcial tem 4 modelos principais e 10 modelos de contrato. Hoje, 12 são idênticos ao shell e 2 divergem: a entidade e o `ContractJson.java`. A spec exige 13 idênticos e 1 transformado, com o leitor do contrato na forma do shell.

### Decisão

A matriz de identidade é:

| Grupo | Quantidade | Regra |
|---|---:|---|
| Modelos principais | 4 | 3 copiados byte a byte (controlador, repositório, serviço) e 1 transformado (entidade) |
| Modelos de contrato | 10 | todos copiados byte a byte, incluindo `ContractJson.java` |
| Total | 14 | 13 byte a byte idênticos ao shell; 1 entidade transformada |

O `ContractJson.java` do parcial deixa de usar o caminho relativo `"contract.json"` e passa a usar a forma do shell:

```java
public static final String CONTRACT_RESOURCE =
        "/" + ContractJson.class.getPackageName().replace('.', '/') + "/contract.json";
```

As duas formas apontam para o mesmo recurso lógico: `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`. A forma do shell é calculada a partir do próprio pacote da classe e resolve o mesmo arquivo.

### Por que

- A spec exige a mesma forma de localização do shell e o mesmo recurso (FR-009).
- O `ContractJson` idêntico reduz a matriz de diferenças a uma única transformação: a entidade.
- A comparação byte a byte dos 13 prova que a única diferença planejada é a entidade.
- O caminho absoluto derivado do pacote funciona para qualquer pacote base e para qualquer `entity_package_name`.

### Alternativas descartadas

- **Manter o `ContractJson` relativo**: criaria uma segunda forma de localização e impediria a matriz "13 idênticos, 1 transformado".
- **Transformar o `ContractJson` no script**: seria uma segunda transformação, contra a spec.
- **Mover o contrato para outro local**: a Fase 2 do roadmap já fixou o local por funcionalidade; mudar agora seria fora de escopo.

### Consequências

- O portão e a guarda precisam afirmar a forma do shell, não a relativa.
- O teste de definição do parcial precisa trocar a "diferença controlada" por "identidade".
- O contrato gerado continua no mesmo local; nenhum projeto já gerado é migrado.

## D3 — Contrato de transformação da entidade

### Contexto

A entidade do shell tem dois blocos de autenticação (campos e construtor; acessórios de usuário e senha) e uma condição de acessórios que depende de `enable_custom_entity_attributes`. O parcial não gera autenticação e usa uma condição mais simples. A transformação precisa ser textual, determinística e validável.

### Decisão

O script aplica exatamente três mudanças na entidade:

1. Troca a condição inicial dos acessórios do identificador:
   - de `#if(${enable_lombok_support} == "false" && ${enable_custom_entity_attributes} == "true")`
   - para `#if(${enable_lombok_support} == "false")`.
2. Remove o bloco de campos e construtor de autenticação, iniciado por `#if(${enable_custom_entity_attributes} == "false")`, que declara `username` e `password` e o construtor de três argumentos.
3. Remove o bloco final de acessórios padrão, iniciado pelo comentário `## uses de standard attributes / accessors + mutators: id, username and password`, que gera os acessórios de identificador, usuário e senha.

Antes de transformar, o script valida que cada marcador ocorre exatamente uma vez. Depois de transformar, ele garante que o arquivo termina com exatamente uma quebra de linha CRLF, a convenção do parcial. Os outros 13 modelos são copiados com `Files.copy(..., REPLACE_EXISTING)`, sem normalização.

### Por que

- A transformação é pequena e legível; um leitor consegue revisar o contrato.
- A validação exata impede que uma mudança futura no shell produza uma entidade parcialmente transformada em silêncio.
- A cópia byte a byte dos 13 preserva o comportamento e as quebras de linha.
- A entidade resultante é byte a byte igual à entidade atual do parcial, o que prova que a feature não muda o comportamento.

### Alternativas descartadas

- **Renderizar a entidade com Velocity e reescrever o resultado**: misturaria a derivação com a renderização e perderia a validação textual.
- **Usar expressões regulares amplas**: poderiam remover trechos vizinhos e esconder uma mudança do shell.
- **Copiar a entidade e editar manualmente**: voltaria a criar uma cópia local e a divergência que a feature elimina.

### Consequências

- O contrato de transformação precisa ser atualizado se a entidade do shell mudar de forma incompatível.
- A falha é explícita: o build do parcial para e diz qual marcador sumiu.
- O golden da Fase 5 registra a entidade esperada.

## D4 — Integração no build do parcial

### Contexto

O parcial é um projeto Maven separado, com `pom.xml` próprio, `xml-maven-plugin` em `generate-resources` e `groovy-maven-plugin` em `process-resources` para o compositor. A derivação precisa rodar antes da cópia de recursos.

### Decisão

Adicionar ao `feature-archetype/pom.xml`:

- uma execução `derive-shared-templates` do `groovy-maven-plugin` em `generate-resources`;
- um recurso `${project.build.directory}/generated-resources`;
- exclusões dos 14 caminhos locais no recurso `src/main/resources`, enquanto as cópias existirem (Fase 2);
- a remoção dessas exclusões na Fase 5, quando as cópias forem apagadas.

A ordem dos recursos é: primeiro `src/main/resources` (POM mínimo e `META-INF/`), depois `target/generated-resources` (14 modelos). As exclusões impedem que uma cópia local vença a derivação.

### Por que

- `generate-resources` roda antes de `process-resources` e antes do empacotamento.
- O recurso gerado é copiado para `target/classes/archetype-resources/`, que é o conteúdo do JAR.
- As exclusões tornam o artefato independente das cópias já na Fase 2, sem esperar a remoção física.
- A ordem dos recursos deixa o POM mínimo na origem e os modelos no diretório gerado.

### Alternativas descartadas

- **Escrever direto em `src/main/resources`**: sujaria a árvore de origem e criaria arquivos gerados versionados.
- **Escrever direto em `target/classes`**: funcionaria, mas misturaria a saída de recursos com a saída de compilação e dificultaria a inspeção.
- **Usar `maven-resources-plugin:copy-resources` em uma execução extra**: adicionaria configuração sem necessidade; o recurso gerado já resolve.

### Consequências

- O POM do parcial fica um pouco maior.
- A inspeção do JAR e a contagem de 14 viram parte do aceite.
- O `mvn clean` remove o diretório gerado e força uma derivação nova.

## D5 — Arnês com visão derivada e cache

### Contexto

O `PartialHarness` monta o pós-processador a partir dos fragmentos e simula a cópia dos 14 modelos. Os portões leem os modelos pela constante `TEMPLATES`, que aponta para a árvore do parcial. Com a fonte única, o arnês precisa ler a saída derivada sem exigir o build do módulo.

### Decisão

Adicionar ao `PartialHarness`:

- `derivedRoot()`: executa a mesma regra da Fase 1 em um diretório temporário e guarda o resultado em cache por instância;
- `derivedTemplate(String relative)`: devolve o arquivo da raiz derivada;
- `partialResource(String relative)`: devolve o arquivo da raiz de recursos do parcial (POM mínimo);
- `template(String relative)`: mantém a leitura da origem até a Fase 4, para não quebrar as suítes antigas.

A Fase 4 troca os portões para `derivedTemplate`/`partialResource`. A Fase 5 remove as cópias locais; a partir daí, `template()` pode ser removido ou mantido como alias.

### Por que

- O arnês lê exatamente o que o build entrega, sem depender do `target/`.
- O cache evita repetir a derivação em cada chamada.
- A separação entre modelos derivados e recursos próprios mantém o POM mínimo acessível.
- A transição em duas fases mantém cada fase verde.

### Alternativas descartadas

- **Ler direto de `target/generated-resources`**: exigiria um build antes dos testes e poderia ler um `target/` antigo.
- **Copiar os 14 modelos para um fixture**: recriaria a duplicação que a feature elimina.
- **Trocar `template()` para a raiz derivada na Fase 3**: quebraria as asserções antigas do `ContractJson` antes da Fase 4.

### Consequências

- O arnês fica maior, mas continua sendo um helper sem dependência de teste no módulo parcial.
- A derivação é executada uma vez por instância do arnês.
- O diretório temporário é removido no fim da JVM.

## D6 — Portão de modelos e portão de definição

### Contexto

O `PartialTemplatesTest` é o portão de modelos: renderiza os 4 principais com Velocity e verifica os 10 de contrato. O `PartialModuleDefinitionTest` é o portão de definição: verifica GAV, `partial=true`, 9 opções, 2 filesets, 14 modelos e a identidade com o shell. Hoje, o segundo afirma uma diferença controlada no `ContractJson`.

### Decisão

- `PartialTemplatesTest`: ler `derivedTemplate`; afirmar o `ContractJson` na forma do shell; afirmar a entidade sem usuário e senha e com a condição do parcial; manter todas as verificações de comportamento (Lombok, atributos customizados, aninhados, enums, ausência de autenticação e configuração).
- `PartialModuleDefinitionTest`: ler `derivedTemplate` para os 14 modelos e `partialResource` para o POM mínimo; trocar a "diferença controlada" por "10 de contrato idênticos, 3 principais idênticos, 1 entidade transformada"; manter 9/2, 35/18, ausência de caminho antigo e ausência de opção fora das 9; manter a verificação opt-in do JAR e acrescentar a entidade normalizada e o `ContractJson` na forma do shell.

### Por que

- Os dois portões passam a testar o que o build realmente entrega.
- A matriz de identidade fica explícita e verificável.
- Nenhuma verificação de comportamento é removida para acomodar a mudança.
- A verificação opt-in continua cobrindo o artefato instalado.

### Alternativas descartadas

- **Criar um terceiro portão só para a identidade**: duplicaria leituras e deixaria o portão de definição desatualizado.
- **Manter a diferença controlada do `ContractJson`**: contradiria a spec.
- **Afirmar só a contagem de 14**: não provaria a transformação da entidade nem a unificação do leitor.

### Consequências

- O diff dos dois portões precisa ser revisado com cuidado.
- A contagem de verificações de comportamento não pode diminuir.
- O artefato instalado passa a ter duas verificações novas.

## D7 — Guarda de divergência

### Contexto

A spec exige uma guarda que verifique 0 cópias locais, 14 modelos derivados, 13 byte a byte idênticos, a entidade normalizada e o leitor do contrato idêntico ao do shell. A guarda precisa falhar antes da remoção e passar depois, e precisa detectar uma cópia ou uma transformação extra.

### Decisão

Criar `PartialSingleSourceGuardTest.groovy`, registrado no runner, com uma função `violations(File partialSource, File shellRoot, File derivedRoot)` que:

1. conta as cópias locais dos 14 modelos na árvore do parcial;
2. executa a derivação em um diretório temporário;
3. confere 14 arquivos derivados;
4. compara 13 arquivos byte a byte com o shell;
5. compara a entidade com o golden `src/test/resources/partial/single-source/entity-expected.java`;
6. compara o `ContractJson` com o shell;
7. verifica que a entidade não tem usuário, senha, construtor de três argumentos nem acessórios de usuário e senha.

A suíte também monta árvores sintéticas em diretório temporário:

- árvore anterior à remoção (com os 14 arquivos): a guarda falha por encontrar as cópias;
- árvore final (sem os 14 arquivos): a guarda passa;
- árvore com uma cópia recolocada: a guarda falha;
- árvore com um dos 13 modelos divergente: a guarda falha;
- árvore com uma transformação extra na entidade: a guarda falha;
- árvore com um marcador obrigatório removido: a derivação falha.

### Por que

- A guarda cobre exatamente os invariantes da spec.
- O golden é uma referência independente da implementação para a entidade.
- As árvores sintéticas provam o "antes e depois" sem depender do histórico do Git.
- A suíte roda no módulo raiz, onde já há runner e classpath de teste.

### Alternativas descartadas

- **Guardar só a contagem de 14**: não detectaria uma cópia local nem uma transformação extra.
- **Comparar a saída gerada byte a byte**: seria o oráculo de paridade da Fase 4 do roadmap, fora de escopo.
- **Colocar a guarda no módulo parcial**: exigiria um segundo runner e dependências de teste novas.

### Consequências

- O runner passa a ter 53 suítes.
- O golden precisa ser atualizado se a entidade do shell mudar; a atualização é deliberada e revisada.
- A guarda é executada no `mvn test` do módulo raiz, antes do `install`.

## D8 — Leitor do contrato unificado

### Contexto

O `ContractJson.java` do shell calcula o caminho absoluto a partir do próprio pacote; o do parcial usa o caminho relativo `"contract.json"`. A spec exige a mesma forma do shell e o mesmo recurso.

### Decisão

Copiar o `ContractJson.java` do shell byte a byte. O parcial passa a usar:

```java
public static final String CONTRACT_RESOURCE =
        "/" + ContractJson.class.getPackageName().replace('.', '/') + "/contract.json";
```

O recurso resolvido é `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`, o mesmo local que o `generator-03` grava e o `generator-04` lê.

### Por que

- A forma do shell é calculada a partir do pacote da classe, então funciona para qualquer pacote base.
- O recurso resolvido é o mesmo; nenhum contrato muda de lugar.
- O `ContractJson` deixa de ser uma exceção na matriz de identidade.
- A mudança é local ao leitor; o formato do contrato não muda.

### Alternativas descartadas

- **Manter o relativo**: contradiz o FR-009 e mantém uma segunda forma.
- **Transformar o `ContractJson` no script**: seria uma segunda transformação, contra o FR-003.
- **Mover o contrato**: fora de escopo e quebraria a Fase 2 do roadmap.

### Consequências

- O portão e a guarda afirmam a forma absoluta.
- O `CombinedScenarioTest` continua encontrando o contrato no mesmo local.
- Nenhum projeto já gerado é migrado.

## D9 — Documentação e teste de consistência

### Contexto

O `ReadmeConsistencyTest` proíbe, entre outros termos, "Fase 3", "Fase 4", "fonte única de modelos" e "oráculo de paridade". A Fase 3 precisa documentar a fonte única sem antecipar a Fase 4 do roadmap.

### Decisão

Na Fase 6, liberar somente o termo "fonte única de modelos". Manter proibidos:

- "Fase 3" (rótulo da fase do roadmap; a spec só autoriza o termo "fonte única de modelos");
- "Fase 4";
- "oráculo de paridade".

Na Fase 7, acrescentar à seção `Archetype Parcial`:

- a origem única dos 14 modelos;
- a cópia de 13 e a transformação da entidade;
- a ausência de cópias locais;
- a guarda de divergência;
- a forma do leitor do contrato e o mesmo recurso;
- a derivação no build, antes do empacotamento.

### Por que

- A spec autoriza exatamente o termo "fonte única de modelos" (FR-022) e mantém "Fase 4" e "oráculo de paridade" proibidos (FR-023).
- O README documenta o mecanismo, não o rótulo da fase do roadmap.
- O teste de consistência continua sendo a guarda contra antecipação.

### Alternativas descartadas

- **Liberar "Fase 3"**: a spec não autoriza; o README não precisa do rótulo.
- **Liberar "Fase 4" ou "oráculo de paridade"**: anteciparia a fase seguinte.
- **Não atualizar o teste**: o README não poderia documentar a fonte única.

### Consequências

- A Fase 6 muda só o teste; a Fase 7 muda só o README.
- O teste negativo com os termos proibidos é parte do aceite.
- A documentação histórica não é tocada.

## D10 — Verificação, CI e comandos de aceite

### Contexto

O CI já instala o shell, instala o parcial, roda o cenário combinado, roda as fixtures e faz a checagem opt-in do JAR. O runner do módulo raiz executa as suítes no `test`.

### Decisão

Não mudar o CI. A ordem existente já é a correta:

```text
1. mvn -B clean install "-Darchetype.test.skip=true"   # shell + suítes do raiz
2. mvn -B -f feature-archetype/pom.xml clean install    # parcial
3. mvn -B test "-Deda.combined=true"                    # cenário combinado
4. mvn -B clean integration-test                        # fixtures do shell
5. mvn -B test "-Deda.verify.installed.jar=true"        # checagem opt-in
```

A Fase 5 acrescenta a guarda ao runner do módulo raiz; ela roda no passo 1, antes do `install`. A checagem opt-in continua no passo 5, depois de o parcial estar instalado.

### Por que

- O CI já respeita a ordem shell → parcial e o Princípio VI.
- A guarda lê fontes e não precisa do JAR instalado; ela roda no passo 1.
- A checagem opt-in precisa do JAR instalado; ela roda no passo 5.
- Nenhum job novo, nenhum checkout duplicado.

### Alternativas descartadas

- **Job separado para a guarda**: duplicaria checkout, JDK e instalação.
- **Rodar a guarda só no passo 5**: ela deixaria de proteger o build principal.
- **Mudar a ordem do CI**: risco desnecessário; a ordem atual já é a documentada.

### Consequências

- O tempo do passo 1 cresce um pouco com a guarda.
- O `mvn -B clean test` local passa a ser o comando mínimo de verificação.
- O `mvn -B -f feature-archetype/pom.xml clean install` é o comando que prova o artefato.

## D11 — Falhas, mensagens e determinismo

### Contexto

A derivação depende da forma da entidade do shell e da presença dos 14 modelos. Uma falha silenciosa produziria um artefato incompleto ou uma entidade parcialmente transformada.

### Decisão

A derivação falha com mensagem clara quando:

- a origem do shell não existe;
- um dos 14 modelos não existe;
- um marcador obrigatório ocorre zero ou mais de uma vez;
- o bloco de autenticação ou o bloco de acessórios não pode ser delimitado;
- a saída não pode ser limpa ou escrita.

As mensagens dizem a regra, o caminho examinado e a ação esperada. A derivação é determinística: não usa data, hora, ordem de diretório ou estado externo; limpa a saída antes de escrever; usa a ordem fixa dos 14 caminhos.

### Por que

- O operador vê a causa e a correção, não um erro genérico.
- A validação exata impede uma transformação parcial.
- O determinismo permite comparar duas execuções e versionar o golden.

### Alternativas descartadas

- **Falhar só na contagem final**: não diria qual marcador sumiu.
- **Avisar e continuar**: produziria um artefato silenciosamente errado.
- **Usar o estado do `target/`**: poderia reaproveitar uma saída antiga.

### Consequências

- O build do parcial fica mais seguro contra mudanças no shell.
- O contrato de derivação precisa ser atualizado quando a entidade mudar de forma incompatível.
- A mensagem de falha é parte do aceite.

## D12 — Fronteira de escopo

### Contexto

A Fase 3 é uma das fases macro do roadmap. A Fase 4 (oráculo de paridade) e as demais fases macro ficam para depois. A spec lista não-objetivos explícitos.

### Decisão

Ficam fora deste ciclo:

- a Fase 4 do roadmap e o oráculo de paridade;
- a migração ou alteração de projetos já gerados;
- a criação de opção nova e a alteração das 35 opções e 18 filesets do shell;
- a alteração das 9 opções e 2 filesets do parcial;
- C1 (topologia em que cada parte é uma biblioteca separada);
- a geração de múltiplas funcionalidades por execução;
- o compartilhamento das 3 peças de autenticação do shell;
- a unificação do POM mínimo com o POM do shell;
- a comparação byte a byte das saídas geradas;
- a alteração da documentação histórica;
- a alteração do comportamento ou da saída do shell;
- a dependência nova de produção;
- as demais fases macro do roadmap.

### Por que

- A spec é explícita sobre os não-objetivos (FR-036 e `Out of Scope`).
- A guarda da Fase 3 é de fonte e de modelos, não de paridade das saídas.
- A Fase 4 tem o próprio ciclo e o próprio oráculo.
- A migração de projetos já gerados mudaria o contrato da Fase 2 do roadmap.

### Alternativas descartadas

- **Aproveitar a derivação para comparar saídas**: seria a Fase 4 antecipada.
- **Unificar o POM mínimo**: mudaria o merge do POM e o contrato da aplicação.
- **Compartilhar autenticação**: mudaria o escopo do parcial.

### Consequências

- O plano não introduz nenhuma opção, dependência de produção ou migração.
- O catálogo e o comportamento do shell permanecem.
- A Fase 4 do roadmap continua com o próprio oráculo.

## Fatos verificados

- O shell tem 35 opções e 18 filesets; o parcial tem 9 opções e 2 filesets.
- O parcial tem 14 modelos: 4 principais e 10 de contrato.
- Hoje, 12 modelos são idênticos ao shell e 2 divergem: a entidade e o `ContractJson.java`.
- A entidade do shell tem dois blocos de autenticação e a condição `#if(${enable_lombok_support} == "false" && ${enable_custom_entity_attributes} == "true")`.
- A entidade do parcial tem a condição `#if(${enable_lombok_support} == "false")` e não tem os dois blocos de autenticação.
- A entidade do shell termina sem quebra de linha; a do parcial termina com CRLF.
- O `ContractJson.java` do shell usa a forma absoluta derivada do pacote; o do parcial usa `"contract.json"`.
- O repositório tem 26 fixtures em `src/test/resources/projects`.
- O runner tem 52 suítes registradas; o diretório tem 55 arquivos `.groovy`, incluindo 3 auxiliares.
- A Fase 5 acrescenta 1 suíte de guarda e 1 golden, totalizando 53 suítes e 56 arquivos `.groovy`.
- O `ReadmeConsistencyTest` proíbe "Fase 3", "Fase 4", "fonte única de modelos" e "oráculo de paridade".
- O CI já instala o shell, instala o parcial, roda o combinado, roda as fixtures e faz a checagem opt-in.
- O `feature-archetype/pom.xml` já tem `xml-maven-plugin` em `generate-resources` e `groovy-maven-plugin` em `process-resources`.
- O `PartialHarness` já simula a cópia dos 14 modelos e monta o pós-processador a partir das fontes.
- O `PartialModuleDefinitionTest` já tem a verificação opt-in do JAR instalado.

## Riscos residuais

| Risco | Mitigação |
|---|---|
| A entidade do shell mudar e a transformação falhar | Validação exata dos marcadores; mensagem clara; contrato documentado. |
| A cópia byte a byte normalizar quebra de linha | `Files.copy` sem transformação; comparação byte a byte. |
| A transformação mudar o comportamento | Comparação com a entidade atual; golden; portão e guarda. |
| O diretório gerado não entrar no JAR | Recurso gerado no POM; inspeção do JAR; contagem de 14. |
| As cópias locais vencerem o recurso gerado | Exclusões na Fase 2; remoção na Fase 5; guarda de 0 cópias. |
| O arnês reler a origem por engano | `derivedTemplate` explícito; portões trocados na Fase 4; guarda. |
| A guarda remover verificação de comportamento | Contagem antes/depois; revisão do diff; critérios de aceite. |
| O README liberar termos futuros | Teste negativo com "Fase 3", "Fase 4" e "oráculo de paridade". |
| O artefato em cache mascarar o resultado | Instalação limpa e ordem shell → parcial → combinado. |
| A origem do shell não estar disponível | Falha clara; ordem shell → parcial no quickstart e no CI. |

## Próximos artefatos

- [data-model.md](./data-model.md): entidades, invariantes e transições.
- [contracts/derivation-contract.md](./contracts/derivation-contract.md): regra de derivação e transformação.
- [contracts/build-and-artifact.md](./contracts/build-and-artifact.md): build, recursos gerados e artefato.
- [contracts/test-harness-and-gates.md](./contracts/test-harness-and-gates.md): arnês, portões, guarda e opt-in.
- [contracts/documentation-and-catalog.md](./contracts/documentation-and-catalog.md): README, termos e catálogo.
- [quickstart.md](./quickstart.md): roteiro de validação.
