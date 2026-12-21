# A2 — Catálogo das paradas obrigatórias e suas mensagens

**Referência normativa**: A2
**Assunto**: `paradas`
**Consumidores**: todos os prompts executáveis (inventário em `01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md`)

## Uso

Este catálogo é a única fonte dos códigos de parada e das mensagens completas. Cada mensagem cita A1 para traduzir os termos técnicos.

## Registro de paradas

O registro tem 17 paradas e 2 confirmações. Cada código tem uma mensagem completa abaixo.

| Código | Gatilho | Site principal |
|---|---|---|
| `STOP-IN-01` | use-case ausente, em branco ou sem marcador | `01/01` Gate A; `02/01` |
| `STOP-IN-02` | contrato ausente, em branco, vazio ou não-objeto | `01/01` Gate B; `02/02` |
| `STOP-IN-03` | contrato antes do use-case | `01/01` Gate C; `02/02` |
| `STOP-IN-04` | destino ausente, relativo, com `~`, com fim de arquivo ou dentro do archetype | `01/01` Gate D; `02/03` |
| `STOP-IN-05` | application name ausente/inválido ou package base explícito inválido | `02/04`; `02/05` |
| `STOP-ENV-01` | JAR instalado não encontrado | `03/02` |
| `STOP-ENV-02` | arquivo ou árvore obrigatória ausente | `01/02`; `03/02`; A3 |
| `STOP-ENV-03` | catálogo ausente ou ilegível | `03/02` |
| `STOP-ENV-04` | pós-processador ausente | `03/02` |
| `STOP-ENV-05` | várias versões e o spec não declara qual usar | `03/02` |
| `STOP-DER-01` | nome de entidade ambíguo | `04/02` |
| `STOP-DER-02` | lista de atributos derivada inválida | `07/03`; `08/02` |
| `STOP-DER-03` | duas fontes de mesma prioridade divergem | `08/01` |
| `STOP-DER-04` | caminho do contrato não absoluto ou falha ao gravar | `08/03`; `08/04` |
| `STOP-OPT-01` | opção do spec inválida ou combinação de opções impossível | `02/06`; `08/02` |
| `STOP-EXEC-01` | falha de catálogo ou pós-processador na geração | `11/01`; `11/03` |
| `STOP-RULE-01` | o procedimento não cobre um caso | A4 |
| `STOP-CONF-01` | pasta de destino ainda não existe | `06/03` |
| `STOP-CONF-02` | já existe módulo com o mesmo nome | `06/03` |

**STOP-IN-01 — use-case ausente**

```text
---
> ## PARADA DURA — STOP-IN-01
>
> **O que aconteceu:** o spec não tem a seção de use-case, ou ela está em branco, ou falta o marcador.
> **Onde está:** no spec, antes do contrato. A seção esperada é "4. USE-CASE".
> **Por que parou:** o procedimento precisa do use-case para inferir a entidade. Gate A.
> **O que não foi executado:** o contrato não foi lido, nada foi derivado e nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Acrescente a seção "4. USE-CASE" com o texto do caso. Exemplo: "O cliente faz um pedido."
> 2. Acrescente o marcador `USE-CASE` à seção que já existe. Exemplo: `USE-CASE: o cliente faz um pedido`.
> 3. Use o template de spec completo. Exemplo: copie as seis entradas do template.
>
> **Sugestão:** use a opção 1 se você tem o texto; use a opção 3 se quer garantir a estrutura.
> **Como retomar:** salve o spec e recomece pelo Gate A do prompt de entrada (`01/01`).
> **O que não fazer:** não infira o nome pelo contrato; não invente um use-case.
> **Segurança:** não coloque segredos ou credenciais no use-case.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-IN-02 — contrato ausente ou inválido**

```text
---
> ## PARADA DURA — STOP-IN-02
>
> **O que aconteceu:** o spec não tem um contrato JSON válido; ele está ausente, em branco, vazio ou não é um objeto.
> **Onde está:** na seção "5. CONTRATO JSON".
> **Por que parou:** o contrato é a fonte da entidade e dos atributos. Gate B.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Acrescente um objeto JSON. Exemplo: `{"entity_name":"Cliente","attributes":{"nome":"Maria"}}`.
> 2. Corrija a sintaxe do objeto existente. Exemplo: feche as chaves e use aspas duplas.
> 3. Use um exemplo do template de contrato. Exemplo: `02-contrato-plano.json`.
>
> **Sugestão:** use a opção 1 para um contrato mínimo; use a opção 3 para um exemplo completo.
> **Como retomar:** salve o spec e recomece pelo Gate B do prompt de entrada (`01/01`).
> **O que não fazer:** não use `{}`; não use array ou texto no lugar do objeto; não infira o nome.
> **Segurança:** não inclua segredos no contrato.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-IN-03 — contrato antes do use-case**

```text
---
> ## PARADA DURA — STOP-IN-03
>
> **O que aconteceu:** o contrato aparece antes do use-case no spec.
> **Onde está:** nas seções "4. USE-CASE" e "5. CONTRATO JSON".
> **Por que parou:** o procedimento lê o use-case antes do contrato. Gate C.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Mova a seção do contrato para depois do use-case. Exemplo: "4. USE-CASE" antes de "5. CONTRATO JSON".
> 2. Mova a seção do use-case para antes do contrato. Exemplo: recorte e cole "4. USE-CASE" no topo.
> 3. Refaga o spec na ordem do template. Exemplo: use as seis entradas na ordem.
>
> **Sugestão:** use a opção 1; é a menor mudança.
> **Como retomar:** salve o spec e recomece pelo Gate C do prompt de entrada (`01/01`).
> **O que não fazer:** não reordene apenas os marcadores; não prossiga.
> **Segurança:** não mova segredos para o use-case.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-IN-04 — destino inválido**

```text
---
> ## PARADA DURA — STOP-IN-04
>
> **O que aconteceu:** a pasta de destino está ausente ou é relativa. Ela tem `~`, marca de fim de arquivo ou fica dentro do archetype.
> **Onde está:** na seção "7. PASTA DE DESTINO" do spec.
> **Por que parou:** o procedimento não pode presumir destino. Gate D.
> **O que não foi executado:** nada foi gerado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Informe um caminho absoluto fora do archetype. Exemplo: `C:/Temp/eda-sandbox`.
> 2. Escolha outra pasta fora do archetype. Exemplo: `D:/projetos/eda`.
> 3. Corrija o caminho inválido. Exemplo: remova `~` e use barras normais.
>
> **Sugestão:** use a opção 1; um caminho absoluto simples evita ambiguidade.
> **Como retomar:** salve o spec e recomece pelo Gate D do prompt de entrada (`01/01`).
> **O que não fazer:** não use a pasta do archetype; não use `src/` nem `target/`; não presuma o diretório atual.
> **Segurança:** não exponha caminhos de usuário em relatórios.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-IN-05 — application name ausente/inválido ou package base explícito inválido**

```text
---
> ## PARADA DURA — STOP-IN-05
>
> **O que aconteceu:** o application name está ausente ou inválido, ou o package base está inválido ou duplicado.
> **Onde está:** nas entradas APPLICATION NAME e PACKAGE BASE do spec.
> **Por que parou:** a identidade da aplicação precisa ser única e não vem da entidade.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Declare o application name. Exemplo: `petshop-feliz`.
> 2. Corrija o application name. Exemplo: remova maiúsculas e underscores.
> 3. Corrija o package base. Exemplo: troque `br.com.drantonio.medico` por `br.com.drantonio`.
>
> **Sugestão:** use a opção 1; o application name é a identidade estável da aplicação.
> **Como retomar:** salve o spec e recomece pela leitura da entrada.
> **O que não fazer:** não use o nome da entidade como application name. Não repita o nome da entidade no package base.
> **Segurança:** não inclua dados sensíveis no application name.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-ENV-01 — JAR não encontrado**

```text
---
> ## PARADA DURA — STOP-ENV-01
>
> **O que aconteceu:** o JAR do archetype não foi encontrado no repositório local.
> **Onde está:** em `~/.m2/repository/com/eda-archetype/eda-archetype/`.
> **Por que parou:** o procedimento precisa do JAR instalado para ler as regras.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Instale o JAR. Exemplo: rode `mvn clean install` na raiz do archetype.
> 2. Confira a versão declarada no spec. Exemplo: use a versão que existe em `.m2`.
> 3. Aponte para o caminho correto. Exemplo: copie o JAR para a pasta esperada.
>
> **Sugestão:** use a opção 1; o `clean install` recria o artefato.
> **Como retomar:** volte ao início e leia o JAR instalado.
> **O que não fazer:** não edite o JAR à mão; não use a árvore-fonte como substituta.
> **Segurança:** não baixe JARs de fontes não confiáveis.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-ENV-02 — arquivo ou árvore obrigatória ausente**

```text
---
> ## PARADA DURA — STOP-ENV-02
>
> **O que aconteceu:** um arquivo obrigatório do procedimento ou a árvore `archetype-resources/` está ausente no JAR.
> **Onde está:** no JAR, em `llm-maven-flags-inference/` ou em `archetype-resources/`.
> **Por que parou:** o JAR está incompleto; o procedimento não pode continuar.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Reinstale o JAR. Exemplo: rode `mvn clean install` na raiz.
> 2. Confira os arquivos listados no mapa. Exemplo: use o índice para listar os arquivos.
> 3. Use um JAR completo. Exemplo: copie o artefato de uma build verde.
>
> **Sugestão:** use a opção 1; a reinstalação recoloca os arquivos.
> **Como retomar:** volte ao início e confira a lista de integridade de A3.
> **O que não fazer:** não continue com um JAR parcial; não crie os arquivos à mão.
> **Segurança:** não altere o JAR instalado.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-ENV-03 — catálogo ausente ou ilegível**

```text
---
> ## PARADA DURA — STOP-ENV-03
>
> **O que aconteceu:** o catálogo de flags está ausente ou não pode ser lido.
> **Onde está:** em `META-INF/maven/archetype-metadata.xml`.
> **Por que parou:** o catálogo é a autoridade sobre defaults e regex.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Reinstale o JAR. Exemplo: rode `mvn clean install`.
> 2. Reconstrua o catálogo. Exemplo: rode `mvn generate-resources`.
> 3. Confira 29 propriedades e 13 filesets. Exemplo: conte os fragmentos.
>
> **Sugestão:** use a opção 1; o JAR completo traz o catálogo.
> **Como retomar:** volte ao início e leia o catálogo.
> **O que não fazer:** não invente flags, defaults ou regex; não use o README como catálogo.
> **Segurança:** não altere o catálogo à mão.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-ENV-04 — pós-processador ausente**

```text
---
> ## PARADA DURA — STOP-ENV-04
>
> **O que aconteceu:** o pós-processador não foi encontrado no JAR.
> **Onde está:** em `META-INF/archetype-post-generate.groovy`.
> **Por que parou:** o pós-processador copia o contrato e gera enums e POJOs.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Reinstale o JAR. Exemplo: rode `mvn clean install`.
> 2. Reconstrua o pós-processador. Exemplo: rode `mvn process-resources`.
> 3. Use um JAR completo. Exemplo: copie o artefato de uma build verde.
>
> **Sugestão:** use a opção 1; a reinstalação recoloca o arquivo.
> **Como retomar:** volte ao início e confira a lista de integridade.
> **O que não fazer:** não gere sem o pós-processador; não edite o JAR.
> **Segurança:** não altere o pós-processador instalado.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-ENV-05 — várias versões instaladas**

```text
---
> ## PARADA DURA — STOP-ENV-05
>
> **O que aconteceu:** há várias versões do archetype instaladas e o spec não declara qual usar.
> **Onde está:** em `~/.m2/repository/com/eda-archetype/eda-archetype/`.
> **Por que parou:** o procedimento não pode escolher a versão por conta própria.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Declare a versão no spec. Exemplo: `archetypeVersion=0.0.1-SNAPSHOT`.
> 2. Escolha uma versão instalada. Exemplo: use a pasta `0.0.1-SNAPSHOT`.
> 3. Remova versões antigas. Exemplo: apague as pastas que não usa.
>
> **Sugestão:** use a opção 1; o spec fica reproduzível.
> **Como retomar:** salve o spec e recomece pela leitura da versão.
> **O que não fazer:** não pegue a versão mais nova em silêncio; não use o pom do projeto hospedeiro.
> **Segurança:** não apague versões sem confirmação.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-DER-01 — nome de entidade ambíguo**

```text
---
> ## PARADA DURA — STOP-DER-01
>
> **O que aconteceu:** o use-case ou o contrato permite mais de um nome de entidade.
> **Onde está:** no use-case ou no contrato, no campo do nome da entidade.
> **Por que parou:** o procedimento não pode escolher a entidade principal no escuro.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Declare `entity_name` no contrato. Exemplo: `"entity_name":"Cliente"`.
> 2. Nomeie a entidade no use-case. Exemplo: "A entidade principal é Cliente."
> 3. Escolha um dos candidatos. Exemplo: use `Cliente` e descarte `Pedido`.
>
> **Sugestão:** use a opção 1; o contrato vence a inferência.
> **Como retomar:** salve o spec e recomece pela derivação do nome.
> **O que não fazer:** não use `MyEntity` em silêncio; não adivinhe.
> **Segurança:** não inclua dados pessoais no nome.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-DER-02 — lista de atributos inválida**

```text
---
> ## PARADA DURA — STOP-DER-02
>
> **O que aconteceu:** um dos campos da entidade tem um nome ou um tipo que o sistema não aceita.
> **Onde está:** no contrato que você enviou, na seção "5. CONTRATO JSON". O trecho com problema é: <segmento>.
> **Por que parou:** o sistema só aceita campos no formato "Tipo:nome" — por exemplo, "String:nome". O valor padrão "String:name" não serve, porque criaria um campo chamado "name" que não existe no seu contrato.
> **O que não foi executado:** o comando do Maven não foi montado, nada foi gerado e nenhum arquivo foi criado.
>
> **Opções de correção:**
> 1. Corrija o campo no contrato para o formato "Tipo:nome" — por exemplo, troque "nome" por "String:nome".
> 2. Remova o campo do contrato, se ele não faz parte da entidade. Exemplo: remova o campo "cpf".
> 3. Escreva a lista completa de campos no contrato, no formato "Tipo:nome,Tipo:nome". Exemplo: "String:nome,Integer:idade".
>
> **Sugestão:** use a opção 1 se o campo é necessário; use a opção 3 se você quer definir a lista inteira.
> **Como retomar:** salve o contrato corrigido e comece o procedimento de novo, desde a leitura do use-case.
> **O que não fazer:** não use "String:name"; não edite o código gerado; não rode o Maven.
> **Segurança:** não coloque senhas, chaves ou credenciais no contrato; não exponha o contrato completo.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-DER-03 — conflito de mesma prioridade**

```text
---
> ## PARADA DURA — STOP-DER-03
>
> **O que aconteceu:** duas fontes de mesma prioridade deram valores diferentes para a mesma flag.
> **Onde está:** nas fontes listadas na mensagem e nas flags afetadas.
> **Por que parou:** o procedimento não pode escolher uma fonte no escuro.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Escolha a fonte A. Exemplo: use o valor do contrato.
> 2. Escolha a fonte B. Exemplo: use o valor da derivação.
> 3. Declare o valor no contrato. Exemplo: `"entity_package_name":"cliente"`.
>
> **Sugestão:** use a opção 3; o valor explícito vence.
> **Como retomar:** salve o spec e recomece pela precedência.
> **O que não fazer:** não adivinhe; não misture as fontes.
> **Segurança:** não mostre segredos das fontes.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-DER-04 — caminho do contrato inválido ou falha ao gravar**

```text
---
> ## PARADA DURA — STOP-DER-04
>
> **O que aconteceu:** o caminho do contrato não é absoluto ou o arquivo não pôde ser gravado.
> **Onde está:** em `entity_contract_file_path` ou no diretório de contratos.
> **Por que parou:** o pós-processador precisa de um arquivo absoluto e legível.
> **O que não foi executado:** nada foi gerado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Informe um diretório absoluto. Exemplo: `C:/Temp/eda-contratos`.
> 2. Corrija a permissão. Exemplo: dê escrita ao seu usuário.
> 3. Use o diretório padrão de contratos. Exemplo: `%LOCALAPPDATA%\eda-archetype\contracts`.
>
> **Sugestão:** use a opção 3; o diretório padrão já é gravável.
> **Como retomar:** salve o contrato e recomece pela materialização.
> **O que não fazer:** não use `none`; não use caminho relativo; não grave no archetype.
> **Segurança:** não grave o contrato em pasta pública.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-OPT-01 — opção do spec inválida**

```text
---
> ## PARADA DURA — STOP-OPT-01
>
> **O que aconteceu:** uma linha do tópico de opções trouxe valor inválido ou combinação impossível.
> **Onde está:** no item 6 do spec, na linha citada pela mensagem.
> **Por que parou:** a opção foi escolhida pelo operador e não pode virar default em silêncio.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Corrija o valor. Exemplo: troque a porta por `9090`.
> 2. Deixe uma só mutabilidade. Exemplo: marque apenas "Somente imutável".
> 3. Remova a linha inválida. Exemplo: apague a linha e siga com o default.
>
> **Sugestão:** use a opção 1; mantém a intenção declarada no spec.
> **Como retomar:** salve o spec e recomece pela leitura das opções em `02/06`.
> **O que não fazer:** não aplique default por conta própria; não rode o Maven.
> **Segurança:** não coloque segredos, chaves ou credenciais nas opções.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-EXEC-01 — falha de catálogo ou pós-processador**

```text
---
> ## PARADA DURA — STOP-EXEC-01
>
> **O que aconteceu:** o catálogo ou o pós-processador falhou durante a geração.
> **Onde está:** na saída do Maven e no componente do JAR que falhou.
> **Por que parou:** a geração não pode continuar com um componente quebrado.
> **O que não foi executado:** o módulo não foi concluído; o relatório final não foi emitido.
>
> **Opções de correção:**
> 1. Reinstale o JAR e repita. Exemplo: `mvn clean install` e gere de novo.
> 2. Corrija o catálogo ou o pós-processador. Exemplo: restaure o fragmento XML.
> 3. Reporte o comando e a saída. Exemplo: anexe o trecho do erro.
>
> **Sugestão:** use a opção 1; a reinstalação resolve a maioria dos casos.
> **Como retomar:** repita a geração do zero.
> **O que não fazer:** não edite o código gerado; não faça patch no JAR.
> **Segurança:** não anexe segredos à saída.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-RULE-01 — caso não coberto**

```text
---
> ## PARADA DURA — STOP-RULE-01
>
> **O que aconteceu:** o procedimento não cobre o caso que o contrato ou o use-case exige.
> **Onde está:** no trecho do contrato ou do use-case que precisa da regra.
> **Por que parou:** o procedimento não pode improvisar.
> **O que não foi executado:** nada foi derivado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. Acrescente a regra ao procedimento. Exemplo: documente o caso e a decisão.
> 2. Consulte o mantenedor. Exemplo: envie o trecho e a dúvida.
> 3. Use uma regra existente. Exemplo: aplique a regra de tipo mais próxima.
>
> **Sugestão:** use a opção 2; a regra nova precisa de decisão do mantenedor.
> **Como retomar:** atualize o procedimento e recomece.
> **O que não fazer:** não improvise; não invente uma flag.
> **Segurança:** não inclua dados sensíveis no relato.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-CONF-01 — pasta de destino inexistente**

```text
---
> ## PARADA DURA — STOP-CONF-01
>
> **O que aconteceu:** a pasta de destino ainda não existe.
> **Onde está:** no caminho absoluto da seção "7. PASTA DE DESTINO".
> **Por que parou:** o procedimento precisa da sua confirmação para criar a pasta.
> **O que não foi executado:** nada foi gerado até você confirmar.
>
> **Opções de correção:**
> 1. Criar a pasta. Exemplo: crie `C:/Temp/eda-sandbox`.
> 2. Escolher outra pasta. Exemplo: use `D:/projetos/eda`.
> 3. Cancelar. Exemplo: responda "cancelar" e o fluxo termina.
>
> **Sugestão:** use a opção 1; a pasta é criada fora do archetype.
> **Como retomar:** confirme a criação e o procedimento continua.
> **O que não fazer:** não crie dentro do archetype; não presuma a pasta.
> **Segurança:** não crie a pasta em local público.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

**STOP-CONF-02 — módulo com o mesmo nome**

```text
---
> ## PARADA DURA — STOP-CONF-02
>
> **O que aconteceu:** já existe um módulo com o mesmo nome do artefato no destino.
> **Onde está:** em `<destino>/<artifactId>`.
> **Por que parou:** o procedimento não pode apagar ou sobrescrever sem sua confirmação.
> **O que não foi executado:** nada foi gerado ou apagado até você confirmar.
>
> **Opções de correção:**
> 1. Sobrescrever o módulo. Exemplo: confirme "sobrescrever".
> 2. Manter o existente e encerrar. Exemplo: confirme "manter".
> 3. Escolher outro destino. Exemplo: use `C:/Temp/eda-sandbox-2`.
>
> **Sugestão:** use a opção 3; evita perder o módulo existente.
> **Como retomar:** confirme a escolha e o procedimento continua.
> **O que não fazer:** não apague o módulo sem confirmação; não use o archetype como destino.
> **Segurança:** não sobrescreva dados sem backup.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```
