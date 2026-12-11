# Contrato — Prompt de modulação

**Artefato**: `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md`
**Versão**: v1 (feature 027)

## Entradas

| Nome | Origem | Obrigatório |
|---|---|---|
| `spec_validada` | `01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md` | sim |
| `destino_validado` | idem | sim |

## Saída

| Nome | Conteúdo |
|---|---|
| `modulo_resolvido` | `tipo`, `projeto_pai`, `target_domain_dir`, `sandbox`, `output_directory`, `verificacao` |

## Cabeçalho obrigatório

As cinco primeiras linhas, nesta ordem:

```text
**Sequência**: <anterior> → <este arquivo> → <próximo>
**Entradas**: `spec_validada`; `destino_validado`
**Entrega**: `modulo_resolvido`
**Paradas**: <códigos>
**Referências normativas**: <caminhos>
```

## Invariantes

1. O prompt é o único dono da decisão de `moduleType`, do projeto pai, do `target_domain_dir` e do sandbox.
2. `target_domain_dir` nunca é igual a `output_directory`.
3. `domain-child` sem projeto pai válido para; `domain-root` não exige pai nem sandbox.
4. Nenhum caminho pode ficar dentro da árvore do archetype.
5. O prompt não repete a linha de comando, o modelo aninhado, a materialização do contrato nem a lista de caminhos.

## Consumidores

| Prompt | O que consome |
|---|---|
| `02/04` coordenadas | `modulo_resolvido.output_directory`; mantém só a mecânica de `outputDirectory` |
| `02/05` linha de comando | `modulo_resolvido` e `coordenadas_modulo` |
| `02/06` execução | `modulo_resolvido` |
| `02/07` verificação | `modulo_resolvido.verificacao` |
| `02/08` relatório | `modulo_resolvido` |

## Verificação

- `ProcedureContractTest` 1.15: cinco campos de cabeçalho presentes.
- `ProcedureContractTest` 1.14: 18 prompts contados.
- `ProcedureContractTest` 1.16 a 1.23: conteúdos exclusivos não aparecem no novo prompt.