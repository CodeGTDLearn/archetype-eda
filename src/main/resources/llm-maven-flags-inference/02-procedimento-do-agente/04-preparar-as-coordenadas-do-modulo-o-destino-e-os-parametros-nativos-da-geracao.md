**Sequência**: `02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md` → `02-procedimento-do-agente/04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` → `03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md`
**Entradas**: `spec_validada`; `destino_validado`; `modulo_resolvido`; `entidade_resolvida`; `catalogo`
**Entrega**: `coordenadas_modulo`
**Paradas**: `STOP-IN-04`, `STOP-IN-05`, `STOP-CONF-01`, `STOP-CONF-02`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Preparar as coordenadas do módulo, o destino e os parâmetros nativos da geração

## 1. Regra do `package`

O archetype declara:

```text
package ${package}.${entity_package_name}
```

Portanto:

- `-Dpackage` é o **pacote-base**.
- O archetype concatena `entity_package_name` automaticamente.
- Nunca inclua o nome da entidade em `-Dpackage`.
- Se a identidade não estiver resolvida, pare com STOP-IN-05.

### Exemplos

Application name `petshop-feliz`, package base `br.com.petshopfeliz`, entidade `Veterinario`:

```text
-Dpackage=br.com.petshopfeliz
```

Resultado:

```java
package br.com.petshopfeliz.veterinario;
```

Errado:

```text
-Dpackage=br.com.petshopfeliz.veterinario
```

Resultado:

```java
package br.com.petshopfeliz.veterinario.veterinario;
```

## 2. Identidade do módulo (propriedades nativas)

A identidade foi resolvida em `01/00` §2.1. Aqui ela vira coordenadas:

- `groupId` = package base resolvido.
- `artifactId` = application name.
- `package` = package base resolvido.
- `entity_package_name` segue `03/02`: o valor explícito no contrato vence; sem valor explícito, deriva de `entity_name` em minúsculas, sem separadores.
- `entity_package_name` não leva separador: `PedidoItem` → `pedidoitem`.
- `artifactId` nunca usa o nome da entidade em kebab-case: `PedidoItem` não vira `pedido-item`.
- `version` = `1.0.0-SNAPSHOT`.
- A SPEC não informa `groupId`, `artifactId` nem `version`.

### Coerência do pacote

- Se o package base terminar com `.` + `entity_package_name`, pare com `STOP-IN-05`.
- Exemplo proibido: package base `br.com.drantonio.medico` com `entity_package_name=medico`.
- O resultado correto é `br.com.drantonio`.

### Exemplos

Application name `petshop-feliz`:
- `artifactId=petshop-feliz`.
- `entity_name=Veterinario`, `entity_package_name=veterinario`.
- Package base `br.com.petshopfeliz` → pacote `br.com.petshopfeliz.veterinario`.

Application name `clinica-dr-antonio`:
- `artifactId=clinica-dr-antonio`.
- `entity_name=Medico`, `entity_package_name=medico`.
- Package base `br.com.drantonio` → pacote `br.com.drantonio.medico`.

## 3. Destino da geração

O destino vai **sempre** na propriedade `outputDirectory` da linha de comando, com o caminho absoluto confirmado no spec. A propriedade é nativa do plugin de geração de archetype e **não** é uma flag do catálogo.

Este prompt não decide o tipo de módulo, o projeto pai, o destino do domínio nem o sandbox: ele consome `modulo_resolvido.output_directory` e mantém apenas a mecânica de montagem de `outputDirectory`.

- O valor precisa ser um caminho absoluto. Caminho relativo, caminho com `~` ou com sinalização de fim de arquivo é recusado com aviso. Pare com STOP-IN-04.
- Use barras normais (`/`) no valor emitido, mesmo no Windows. O caminho do destino é normalizado para barras normais antes de comparar e de emitir.
- Sem barra final e sem quebra de linha. Normalize espaços e barra final antes de comparar e de emitir.
- Destino dentro da árvore do archetype é proibido, sem exceção. Pare com STOP-IN-04.
- Não use caminho absoluto de usuário ou de máquina no procedimento.
- O módulo nasce em `<destino>/<artifactId>`; não existe movimentação posterior.

## 4. Confirmações do destino

Antes de montar a command line, confirme o destino:

- o destino vem da marcação `PASTA DE DESTINO` do spec — nunca do contrato;
- o destino é absoluto e está fora da árvore do archetype;
- exiba o destino absoluto ao operador **antes de executar**, junto do resultado da validação. O destino precisa ser válido e ficar fora da árvore do archetype;
- se o destino estiver dentro da árvore do archetype, recuse com aviso e pergunte onde fica o destino. Se o operador insistir, finalize o fluxo com a mensagem de STOP-IN-04;
- se a pasta de destino ainda não existir, pare com STOP-CONF-01 e pergunte uma vez exibindo o caminho completo. Ofereça criar a pasta, escolher outra pasta ou cancelar. Só crie após a confirmação;
- se já existir um módulo com o mesmo nome do artefato, pare com STOP-CONF-02. Ofereça "sobrescrever o módulo", "manter o existente e encerrar" ou "escolher outro destino". Nunca apague nada por conta própria.

## 5. Confirmações da identidade

Antes de montar a command line, confirme e exiba:

- application name;
- package base resolvido;
- `groupId`;
- `artifactId`;
- `package`;
- pacote completo da entidade;
- nome do jar (`<artifactId>-<version>.jar`).

## 6. Tipo de modulo (`moduleType`)

O tipo de modulo e inferido pelo contexto do destino (FR-015) e confirmado no spec:

- destino dentro de um projeto pai com marcador `domain-root` -> `domain-child`;
- destino que ainda nao existe como raiz -> `domain-root`.

Regras:

- `domain-root` gera o modulo raiz completo com `<edaModuleType>domain-root</edaModuleType>`.
- `domain-child` exige o diretorio do projeto pai: o primeiro `pom.xml` acima do destino precisa ter `<edaModuleType>domain-root</edaModuleType>`. Se o primeiro pom nao tiver o marcador, interrompa com aviso e nao continue subindo.
- O filho nasce em sandbox (`archetype-sandbox-*`) e copia para o pai apenas o dominio, as duas arvores de teste e o contrato namespaced.
- Os valores `maven-root`, `maven-child`, `microservice-root` e `microservice-child` sao reservados: recuse antes de executar o Maven.
- Um valor fora dos seis permitidos tambem e recusado antes do Maven.
- O comando do filho roda a partir da raiz do pai e a verificacao usa `mvn -q test-compile`.
