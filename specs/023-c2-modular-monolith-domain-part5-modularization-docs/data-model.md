# Data Model: Documentação do Sistema de Modularização C2

**Feature**: `023-c2-modular-monolith-domain-part5-modularization-docs`
**Date**: 2026-12-08
**Spec**: [spec.md](./spec.md)

## Visão geral

A feature não cria dados de aplicação nem esquema de banco. O “modelo” é o conjunto de artefatos documentais e de verificação que precisam existir no README e na suíte de consistência. Cada entidade abaixo tem um `Pronto quando` verificável por leitura ou por teste.

## Entidades

### ReadmeSystemSection

A seção pública que explica o sistema C2 de ponta a ponta.

| Campo | Tipo | Regra |
|---|---|---|
| `anchor` | texto | `sistema-de-modularizacao-c2`; única no README. |
| `title` | texto | `Sistema de Modularização C2 🧭`; leva o link `↑ topo`. |
| `intro` | texto | Uma frase que define a visão ponta a ponta. |
| `subsections` | lista | 11 subseções, na ordem 1–11. |
| `diagram` | bloco `text` | Duas rotas convergindo para o mesmo app. |
| `example` | `Example` | Cliente → Produto no app `clinica-dr-antonio`. |
| `links` | lista | Liga para modularização, parcial, testabilidade, flags e instalação. |

**Validação**: a âncora existe; o título aparece; as 11 subseções existem; o diagrama e o exemplo estão presentes; nenhum link aponta para uma âncora inexistente.

### Subsection

Uma parte numerada da seção.

| Campo | Tipo | Regra |
|---|---|---|
| `number` | inteiro | 1 a 11. |
| `title` | texto | Título curto e descritivo. |
| `requiredTokens` | lista | Tokens mínimos verificados pela checagem correspondente. |
| `forbiddenTokens` | lista | Tokens que não podem aparecer na subseção. |

**Validação**: cada subseção tem título e tokens; nenhuma subseção repete o escopo de outra.

### Route

Um dos dois caminhos de geração.

| Campo | Tipo | Regra |
|---|---|---|
| `name` | texto | `shell` ou `parcial`. |
| `creates` | texto | O shell cria o app e a primeira funcionalidade; o parcial acrescenta uma funcionalidade. |
| `installCommand` | texto | Comando de instalação correspondente. |
| `sentinel` | texto | `__eda_partial_sentinel__` apenas no parcial. |
| `target` | texto | O shell escreve em `<destino>/<artifactId>`; o parcial escreve na raiz do app. |

**Validação**: as duas rotas aparecem; os comandos de instalação aparecem; o sentinela aparece; o parcial não recria app, POM, configuração, rotas ou autenticação.

### Example

O cenário didático Cliente → Produto.

| Campo | Tipo | Regra |
|---|---|---|
| `appName` | texto | `clinica-dr-antonio`. |
| `packageBase` | texto | `br.com.drantonio`. |
| `shellEntity` | texto | `Cliente` no pacote `br.com.drantonio.cliente`. |
| `partialEntity` | texto | `Produto` no pacote `br.com.drantonio.produto`. |
| `contracts` | lista | `src/test/resources/br/com/drantonio/cliente/contract/contract.json` e `.../produto/contract/contract.json`. |
| `finalTree` | bloco `text` | `ApiStarter.java`, `config/`, `cliente/`, `produto/` e os dois contratos. |

**Validação**: o app, o package base, as duas entidades, os dois contratos e a árvore final aparecem; nenhum caminho antigo de contrato é citado.

### ConsistencyCheck

Uma checagem anti-drift da suíte `ReadmeConsistencyTest.groovy`.

| Campo | Tipo | Regra |
|---|---|---|
| `id` | texto | `3.3`, `3.9.11`, `3.10.1` … `3.10.12`. |
| `scope` | texto | `README`, `systemSection` ou `ciSection`. |
| `requiredTokens` | lista | Tokens que precisam existir. |
| `forbiddenTokens` | lista | Tokens que não podem existir. |
| `expected` | texto | `PASS` ou `FAIL` para a condição. |

**Validação**: cada check tem um escopo e um resultado esperado; nenhum check existente é removido ou enfraquecido.

### CiPipeline

A sequência documentada de integração contínua.

| Campo | Tipo | Regra |
|---|---|---|
| `steps` | lista ordenada | 6 passos. |
| `commands` | lista | Shell, parcial, cenário combinado, oráculo, fixtures e JAR instalado. |
| `order` | texto | A ordem é parte do contrato. |
| `source` | texto | `.github/workflows/ci.yml:29-57`. |

**Validação**: os seis comandos aparecem na seção de CI e na subseção 10; a ordem é a mesma do workflow.

### GlossaryTerm

Um termo técnico explicado no glossário.

| Campo | Tipo | Regra |
|---|---|---|
| `term` | texto | Termo canônico. |
| `explanation` | texto | Explicação simples, em uma frase. |
| `where` | texto | Onde o termo aparece. |

**Validação**: todo termo técnico usado no corpo tem uma definição na primeira ocorrência e uma linha no glossário; a definição é a mesma.

### Phase

Uma fase do plano.

| Campo | Tipo | Regra |
|---|---|---|
| `number` | inteiro | 1 a 7. |
| `name` | texto | Nome exato da spec. |
| `userStory` | texto | US1 a US7. |
| `priority` | texto | P1 a P7. |
| `dependsOn` | lista | Fase anterior, ou vazio na Fase 1. |
| `tests` | texto | O mínimo de teste da fase. |

**Validação**: a ordem é 1 → 7; o vínculo Fase ↔ US ↔ Prioridade é fixo; nenhuma fase depende de fase futura.

### ValidationScenario

Um cenário do quickstart.

| Campo | Tipo | Regra |
|---|---|---|
| `id` | inteiro | 1 a 7. |
| `command` | texto | Comando Maven ou `Select-String`. |
| `expected` | texto | Resultado observável. |
| `sideEffect` | texto | Nenhum, exceto a contraprova controlada da Fase 7. |

**Validação**: cada cenário tem comando e resultado esperado; a contraprova restaura o README antes do build final.

## Relacionamentos

- `ReadmeSystemSection` contém 11 `Subsection`.
- `ReadmeSystemSection` contém 1 `Example` e 1 diagrama.
- `Example` referencia 2 `Route` e 2 contratos.
- `ConsistencyCheck` protege `ReadmeSystemSection` e `CiPipeline`.
- `Phase` cobre um conjunto de `Subsection` e `ConsistencyCheck`.
- `ValidationScenario` valida uma ou mais `Phase`.

## Regras de validação transversais

1. A seção tem âncora única e título com link para o índice.
2. O índice aponta para a seção.
3. A seção não menciona “Fase 3”.
4. A seção não publica contagens de pastas, suítes, checks ou fixtures.
5. A seção publica 35/18, 9/2, 14 modelos, 13 + 1 e 20 arquivos.
6. A seção de CI publica os seis passos na ordem do workflow.
7. As 12 checagens anti-drift existem e passam; a 3.10.10 exige a ordem dos comandos e a 3.10.12 exige que toda âncora citada exista.
8. Nenhum código de produção, catálogo, opção, fileset ou comportamento muda.
9. A documentação histórica permanece inalterada.
10. O build termina verde com 54/54 suítes.

## Volume e escala

- 1 README.
- 1 arquivo de teste modificado.
- 1 seção nova com 11 subseções.
- 1 item no índice.
- 12 checagens anti-drift.
- 6 passos de CI.
- 7 fases.
- 0 dependências novas.

## Transições de estado

| Estado | Entrada | Saída |
|---|---|---|
| Seção ausente | Fases 1–3 | O teste permite os termos, mas a seção ainda não existe. |
| Seção aberta | Fase 4 | Topologia, rotas e exemplo existem. |
| Seção completa | Fases 5–6 | Arquitetura, contrato, fonte única, oráculo, limites e CI existem. |
| Seção guardada | Fase 7 | As 12 checagens impedem a remoção silenciosa. |

## Fora do modelo

- Dados de aplicação, banco de dados, autenticação, POM e templates Java não fazem parte do modelo desta feature; são apenas assuntos documentados.
- Contagens de suítes, checks e fixtures não são modeladas como dados publicados; são proibidas no README.
