# Contrato: Selos, Build-Time e Manifesto

**Feature**: `037-auditoria-das-03-fases-de-processamento`

Este contrato fixa como o build gera os selos e o manifesto sem alterar os arquivos-fonte do procedimento.

## 1. Entradas e saídas do build

| Item | Caminho | Regra |
|---|---|---|
| Pasta-fonte do procedimento | `src/main/resources/llm-maven-flags-inference/` | 54 arquivos; nunca é editada |
| Mapa | `src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md` | Fonte única da ordem global e do inventário |
| Stamper | `src/main/groovy/ArchetypePromptAuditStamper.groovy` | Executado pelo `groovy-maven-plugin` em `process-resources` |
| Cópia empacotada | `target/classes/llm-maven-flags-inference/` | 54 arquivos; 48 Markdown selados; 6 JSON copiados byte a byte |
| Manifesto | `target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv` | Fora de `llm-maven-flags-inference/`; entra no JAR |

O `pom.xml` exclui `llm-maven-flags-inference/**` da cópia padrão de recursos. O stamper limpa `target/classes/llm-maven-flags-inference/` antes de copiar, para não deixar arquivo antigo de build anterior.

## 2. Algoritmo do selo

```text
material = UTF-8(relativePath) + byte 0x00 + bytes(arquivoFonte)
seal = hexMinusculo(SHA-256(material))[0..7]
```

- `relativePath` usa `/` e começa na subpasta de categoria; exemplo: `01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`.
- O selo tem 8 caracteres hexadecimais minúsculos; exemplo: `a1b2c3d4`.
- O stamper valida que os 54 selos são únicos; se houver repetição, o build falha.
- O mesmo arquivo-fonte e o mesmo caminho produzem sempre o mesmo selo (FR-001).

## 3. Transformação da cópia empacotada

- **48 arquivos Markdown**: o conteúdo-fonte é copiado e recebe, no final, uma quebra de linha (se faltar), uma linha em branco e a última linha `<!-- EDA-PROMPT-SEAL: <seal> -->`. O arquivo-fonte não recebe nada.
- **6 arquivos JSON** (`12-templates-de-contrato/*.json`): cópia byte a byte, sem linha de selo, para permanecerem JSON válidos e idênticos ao fonte. O selo existe no manifesto e é usado quando o JSON for acionado.
- **Prompt de entrada** (`01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`): recebe a instrução de `contracts/procedure-instruction-contract.md` antes da linha de selo. A linha de selo continua sendo a última linha do arquivo empacotado.
- Nenhum dos 54 arquivos-fonte muda; os 6 JSON-fonte e o mapa-fonte permanecem idênticos (FR-002, FR-021, FR-025).

## 4. Formato do manifesto

Arquivo UTF-8, uma linha por entrada, separada por `|`, com campos `chave=valor`:

```text
# EDA-PROMPT-AUDIT MANIFEST v1
entry|order=1|path=01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md|seal=a1b2c3d4|policy=sempre|condition=
entry|order=43|path=11-execucao-e-relatorio-final/05-emitir-relatorio-final.md|seal=b2c3d4e5|policy=sempre|condition=
entry|order=44|path=12-templates-de-contrato/01-schema-contrato.json|seal=c3d4e5f6|policy=condicional|condition=...
entry|order=50|path=13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md|seal=d4e5f6a7|policy=sob-demanda|condition=...
```

- Os valores são percent-encoded em UTF-8; exemplo: espaço vira `%20`.
- `order` segue o inventário do mapa de 1 a 54.
- `policy` é `sempre`, `condicional` ou `sob-demanda`.
- `condition` é vazio para `sempre` e não vazio para `condicional` e `sob-demanda`.
- O manifesto tem exatamente 54 linhas `entry`, com os mesmos caminhos da pasta-fonte (FR-003, FR-004, FR-005).

## 5. Classificação e condições objetivas

### 5.1 Política `sempre` (ordem 1 a 43)

Os 43 documentos da ordem global do mapa, incluindo o prompt de entrada, os prompts executáveis e os documentos de enquadramento. Condição vazia; obrigatórios em todo ciclo.

### 5.2 Política `condicional` (ordem 44 a 49)

| Ordem | Caminho relativo | Condição objetiva de acionamento |
|---:|---|---|
| 44 | `12-templates-de-contrato/01-schema-contrato.json` | Contrato de entrada presente e validação de schema executada. |
| 45 | `12-templates-de-contrato/02-contrato-plano.json` | Contrato com atributos simples, sem objeto aninhado, enum ou tipo do projeto. |
| 46 | `12-templates-de-contrato/03-contrato-objetos-aninhados.json` | Contrato com pelo menos um objeto aninhado. |
| 47 | `12-templates-de-contrato/04-contrato-enums.json` | Contrato com campo de enum ou lista de constantes em maiúsculas. |
| 48 | `12-templates-de-contrato/05-contrato-tipos-do-projeto.json` | Contrato referencia tipo do projeto fora de `java.lang`. |
| 49 | `12-templates-de-contrato/06-contrato-attributes-explicito.json` | Contrato declara o bloco `attributes` explicitamente. |

### 5.3 Política `sob-demanda` (ordem 50 a 54)

| Ordem | Caminho relativo | Condição objetiva de acionamento |
|---:|---|---|
| 50 | `13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md` | Uma mensagem de parada precisa ser interpretada ou traduzida. |
| 51 | `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md` | Uma parada obrigatória é acionada no ciclo. |
| 52 | `13-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md` | A integridade do JAR ou do procedimento é verificada. |
| 53 | `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md` | Há dúvida sobre fonte da verdade, proibição, determinismo ou segurança. |
| 54 | `13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md` | É preciso validar dependência entre flags. |

## 6. Regras de falha do build

O build falha com mensagem clara quando:
- a pasta-fonte não tem 54 arquivos ou a distribuição 48 Markdown / 6 JSON / 43 documentos / 6 condicionais / 5 sob-demanda não confere com a tabela do mapa;
- o mapa não é legível ou não lista os 54 caminhos na ordem esperada;
- dois arquivos produzem o mesmo selo;
- o prompt de entrada ou o modelo de instrução está ausente;
- o manifesto não é gravado em `target/classes/META-INF/archetype_prompt_audit/`.
