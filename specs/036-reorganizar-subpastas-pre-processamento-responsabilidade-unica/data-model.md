# Data Model: Reorganização das Subpastas do Procedimento de Inferência

**Feature**: `036-reorganizar-subpastas-pre-processamento-responsabilidade-unica` | **Date**: 2026-12-21

Este modelo descreve as entidades da reorganização do procedimento empacotado `llm-maven-flags-inference`. Não há banco de dados: os dados são arquivos do procedimento, o inventário de categorização e o mapa que fixa a ordem.

## Categoria

Representa um assunto único que agrupa arquivos de mesma responsabilidade.

| Campo | Tipo | Regra |
|---|---|---|
| `nome` | texto | Descritivo, em minúsculas e hífens; identifica a responsabilidade sem abrir os arquivos |
| `responsabilidade` | texto | Um único assunto coeso; não compartilha responsabilidade com outra categoria |
| `ordem` | inteiro | Posição progressiva da categoria no fluxo de uso, sem lacunas |
| `subpasta` | referência a Subpasta | Uma única subpasta por categoria |

**Regras de validação**:
- Toda categoria derivada da Fase 1 tem exatamente uma subpasta.
- Nenhuma categoria fica vazia após a distribuição da Fase 3 (FR-001, FR-002, SC-002).
- A lista de categorias e os nomes são derivados da leitura dos 54 arquivos, não fixados antes da Fase 1.

## Subpasta

Representa uma pasta de categoria dentro de `llm-maven-flags-inference/`.

| Campo | Tipo | Regra |
|---|---|---|
| `numero` | texto (2 dígitos) | Contínuo a partir de `01`, sem lacunas; segue a ordem das categorias |
| `nome` | texto | Derivado da categoria; minúsculas, hífens, sem acento |
| `caminho` | texto | Relativo a `llm-maven-flags-inference/`; único |
| `categoria` | referência a Categoria | Uma única categoria |
| `arquivos` | lista de ArquivoDeProcedimento | Apenas arquivos da responsabilidade da categoria, ou a pasta de templates intacta |

**Regras de validação**:
- `numero` e `nome` formam um caminho único; não existe colisão entre subpastas (FR-004, SC-003).
- A ordem numérica das subpastas é igual à ordem progressiva do fluxo e à ordem do mapa.
- A subpasta de templates de contrato pode mudar de nome ou número, mas mantém os 6 JSON com conteúdo idêntico (FR-007).

## ArquivoDeProcedimento

Representa um arquivo do procedimento: prompt, referência normativa, arquivo de apoio ou template de contrato.

| Campo | Tipo | Regra |
|---|---|---|
| `caminho_atual` | texto | Caminho relativo a `llm-maven-flags-inference/` antes da movimentação |
| `caminho_novo` | texto | Destino proposto na Fase 1, igual ao mapa após a Fase 4; único |
| `tipo` | enum | `prompt`, `referencia_normativa`, `arquivo_de_apoio` ou `template_de_contrato` |
| `assunto` | texto | Um único assunto; o critério é o assunto que o arquivo decide ou produz |
| `categoria` | referência a Categoria | Exatamente uma categoria para prompts e referências; templates de contrato ficam marcados como conteúdo intacto |
| `compartilhado` | booleano | `true` quando a referência é usada por mais de uma categoria (subpasta comum); `false` quando exclusiva |
| `numeral` | texto (2 dígitos) | Contínuo a partir de `01` dentro da subpasta; igual à ordem real de uso |
| `nome` | texto | Nome descritivo em minúsculas e hífens, com numeral de dois dígitos e extensão preservada |
| `hash_conteudo` | texto | Hash do conteúdo antes/depois; obrigatoriamente igual para os 6 templates de contrato |
| `alteracao_permitida` | enum | `caminhos_e_referencias` para prompts; `nenhuma` para templates de contrato |

**Regras de validação**:
- Todo arquivo aparece uma única vez no inventário e no mapa (FR-009, FR-011).
- Prompts e referências normativas são classificados em exatamente uma categoria antes da movimentação (FR-008).
- Referências compartilhadas vão para a subpasta comum; exclusivas e arquivos de apoio exclusivos vão para a subpasta da categoria (FR-005, FR-006).
- Texto de prompt só pode mudar em tokens de caminho e referência (FR-012).
- Os 6 JSON de templates de contrato mantêm `hash_conteudo` idêntico (FR-007, SC-007).

## InventarioCategorizado

Saída da Fase 1 e insumo das Fases 2 a 4.

| Campo | Tipo | Regra |
|---|---|---|
| `contagem_inicial` | objeto | 54 arquivos, 48 Markdown, 6 JSON, distribuição 8/16/19/6/5 |
| `categorias` | lista de Categoria | Ordenada pela sequência real do fluxo, sem lacunas |
| `itens` | lista de ArquivoDeProcedimento | Um registro por arquivo; 54 itens |
| `regras_destino` | lista de texto | Regras explícitas para referências compartilhadas, referências exclusivas, arquivos de apoio e templates de contrato |
| `contagem_final` | objeto | Preenchida na Fase 4/5: total de arquivos, Markdown, JSON e distribuição por subpasta |

**Regras de validação**:
- `itens` cobre 100% dos arquivos atuais, sem sobra nem falta (SC-001).
- Nenhum item fica sem categoria ou com duas categorias.
- Os 6 templates de contrato ficam marcados como conteúdo intacto, e não como prompts (FR-007).
- `contagem_final` é recalculada da árvore real e comparada com o mapa e o README.

## Mapa

Documento do procedimento (caminho atual `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md`, sujeito a novo caminho após a Fase 3) que é a fonte única do inventário e da ordem global.

| Campo | Tipo | Regra |
|---|---|---|
| `inventario` | lista de caminhos | Todos os 54 arquivos do procedimento, cada um uma vez |
| `ordem_global` | lista de caminhos | Documentos de execução na ordem real de uso (43 documentos no estado atual; contagem final registrada) |
| `contagem_markdown` | inteiro | Igual à quantidade real de arquivos Markdown |
| `contagem_json` | inteiro | 6, inalterado |
| `distribuicao` | lista de inteiros | Uma entrada por subpasta, na ordem numérica; soma igual ao total de arquivos |
| `caminhos_antigos` | lista | Deve ficar vazia em uso operacional (apenas registros de migração desta spec podem citar caminhos antigos) |

**Regras de validação**:
- `inventario` e `ordem_global` coincidem em conteúdo com a árvore real do procedimento (FR-011, SC-006).
- A ordem global corresponde ao fluxo real de uso, do início ao fim.
- `contagem_markdown + contagem_json` = total de arquivos = soma de `distribuicao`.
- O mapa não cita caminho antigo em uso operacional (FR-020, SC-010).

## Referencia

Representa uma citação de caminho no corpo de um prompt, referência normativa, mensagem de parada ou mapa.

| Campo | Tipo | Regra |
|---|---|---|
| `origem` | texto | Arquivo que contém a citação |
| `token_antigo` | texto | Caminho exato antes da reorganização |
| `token_novo` | texto | Caminho exato após a reorganização, segundo o inventário |
| `destino_existe` | booleano | `true` ao fim da Fase 4; 0 referências quebradas (FR-010) |
| `tipo_mudanca` | enum | `caminho_ou_referencia` (única alteração textual permitida em prompt) |

**Regras de validação**:
- Toda referência cruzada aponta para caminho existente (SC-005).
- A substituição usa o token exato, preservando o restante do texto (FR-012).
- Mensagens de parada apontam para o arquivo dono da regra.

## Movimentacao e TransacaoDeMovimentacao

Representam a operação física de renomear/mover/renumerar arquivos e subpastas.

| Campo | Tipo | Regra |
|---|---|---|
| `operacoes` | lista | Cada operação tem origem, destino e tipo (`subpasta`, `arquivo`) |
| `hash_origem` | texto | Hash do conteúdo antes da movimentação quando aplicável |
| `hash_destino` | texto | Hash após a movimentação; igual ao de origem para movimentação pura |
| `estado` | enum | `em_andamento`, `aplicada` ou `revertida` |
| `colisoes` | lista | Nomes de destino já existentes, inclusive diferenças apenas de maiúsculas/minúsculas |
| `resultado` | enum | `sucesso` ou `falha_com_rollback` |

**Regras de validação**:
- Colisão detectada antes de qualquer escrita bloqueia a transação (FR-016, FR-021).
- Qualquer falha no meio do caminho dispara rollback completo: a árvore final é idêntica à anterior e 0 estado parcial permanece (SC-013).
- Subpastas antigas vazias só são removidas após o sucesso; nenhuma cópia de compatibilidade é criada.

## Verificacao

Representa uma prova automatizada ou manual repetível de um requisito.

| Campo | Tipo | Regra |
|---|---|---|
| `id` | texto | Identificador da verificação (ex.: `V-JSON`, `V-MAPA`, `V-SUITES`, `V-JAR`, `V-REGRESSAO`, `V-ROLLBACK`) |
| `tipo` | enum | `hash_json`, `mapa`, `referencia`, `numeracao`, `suite`, `jar_instalado`, `rollback` ou `nao_regressao` |
| `entrada` | texto | Comando, arquivo ou cenário usado |
| `esperado` | texto | Resultado objetivo e mensurável |
| `resultado` | enum | `passou` ou `falhou` |

**Regras de validação**:
- 100% das verificações passam ao final da Fase 6 (FR-018, SC-008).
- A verificação do JAR instalado confirma a árvore nova e 0 caminho antigo em uso operacional (FR-022, SC-014).
- A verificação de rollback prova restauração idêntica da árvore em falha simulada (FR-021, SC-013).

## EvidenciaNaoRegressao

Representa a comparação antes/depois de um cenário de geração existente.

| Campo | Tipo | Regra |
|---|---|---|
| `spec_entrada` | texto | Mesma spec de homologação e mesmas flags antes e depois |
| `saida_comparavel` | lista | Estrutura de pastas, contrato materializado e linha de comando |
| `resultado` | enum | `equivalente` (obrigatório) ou `divergente` (bloqueia a fase) |

**Regras de validação**:
- A mesma spec e as mesmas flags produzem o mesmo módulo, os mesmos arquivos e o mesmo contrato (FR-015, SC-009).
- Catálogo de flags, regras de negócio, pós-processador, templates Java e constitution permanecem inalterados (FR-014, SC-007).

## Transições de estado

```text
[54 arquivos nas cinco subpastas atuais]
        │  Fase 1: inventário e categorização
        ▼
[inventário categorizado + categorias ordenadas]
        │  Fase 2: subpastas criadas/renomeadas/renumeradas
        ▼
[subpastas de categoria vazias, com 6 JSON intactos]
        │  Fase 3: movimentação transacional (rollback em falha)
        ▼
[árvore final: um arquivo na categoria certa, numerado 01..N]
        │  Fase 4: referências + mapa atualizados
        ▼
[mapa = árvore; 0 referência quebrada; 0 caminho antigo operacional]
        │  Fase 5: README + testes + verificações atualizados
        ▼
[suítes verdes; contagens do README = árvore]
        │  Fase 6: JAR instalado + não regressão + integridade
        ▼
[verificação final concluída]
```

- Nenhum arquivo é movido antes do inventário da Fase 1.
- Nenhuma subpasta antiga é removida antes da movimentação bem-sucedida.
- O mapa só é reescrito depois que a árvore final está estável.
- Falha em qualquer movimentação volta ao estado imediatamente anterior à transação.
- Mudanças em README, testes e verificações acompanham a árvore e o mapa no mesmo movimento da Fase 5.
