# Contrato: Documentação Pública

**Feature**: `017-recompose-procedure-files`
**Fonte de verdade**: [spec.md](../spec.md), Fase 5
**Data**: 2026-12-02

## Aplicação

A documentação pública é composta por `README.md` e `_gen/speckit-gen-constitution.md`. Ela deve publicar o mesmo contrato que as 11 suítes verificam. Nenhuma referência operacional aos 13 nomes antigos pode permanecer.

## README.md

### Contagens

A seção de inventário (`README.md:501-516`) passa a publicar:

- 29 arquivos.
- 23 Markdown.
- 6 JSON.
- 5 subpastas.
- Distribuição 2 / 7 / 10 / 6 / 4.

### Diagrama da cadeia

O diagrama de dez passos é substituído pela ordem de 19 documentos da Fase 2, com os caminhos completos. A ordem é a mesma de `contracts/procedure-inventory.md`.

### Seções e caminhos

| Local | O que muda |
|---|---|
| `README.md:706` | cinco pastas e 19 documentos ordenados. |
| `README.md:729,761,773,813-814,869,948,1098,2066,2120,2192,2257` | caminhos de entrada passam a apontar para os novos donos. |
| `README.md:833-838` | tabela com as dez regras e respectivos papéis. |
| `README.md:905,1094` | novos proprietários de execução e parâmetros. |
| `README.md:1219` | 29 arquivos em cinco categorias. |
| `README.md:1942` | atributos, sistema de tipos e modelo aninhado. |
| Após `README.md:922-925` | nova subseção `### 05-referencias-normativas-do-procedimento`. |

### Subseção 05

- Título exato: `### 05-referencias-normativas-do-procedimento`.
- Posição: imediatamente após o bloco de `04-templates-de-contrato` em `README.md:922-925`.
- Conteúdo: descreve as quatro referências A1–A4.
- Limite: menos de 800 caracteres.
- Não repete o inventário dos 29 caminhos.

## _gen/speckit-gen-constitution.md

A linha 211 passa a declarar:

- 29 arquivos.
- Cinco subpastas.

O restante da constitution permanece inalterado.

## Regras de consistência

- As contagens do README e da constitution devem coincidir com a árvore.
- O diagrama deve ter 19 documentos na ordem da Fase 2.
- A subseção `05` deve ter menos de 800 caracteres.
- Nenhuma referência operacional aos 13 nomes antigos.
- Os caminhos citados devem existir na árvore final.
- A tabela de regras deve listar dez arquivos e seus papéis.

## Verificação

- Ler as contagens e comparar com 29 / 23 / 6 / 5 e 2 / 7 / 10 / 6 / 4.
- Ler o diagrama e comparar com a ordem de `contracts/procedure-inventory.md`.
- Medir a subseção `05` e exigir menos de 800 caracteres.
- Procurar os 13 nomes antigos e exigir 0 referências operacionais.
- Executar os quatro comandos de aceite depois da atualização.
