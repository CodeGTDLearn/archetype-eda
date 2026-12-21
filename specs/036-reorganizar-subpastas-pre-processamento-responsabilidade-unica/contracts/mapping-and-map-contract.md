# Contrato: inventário de migração, mapa e referências

**Feature**: `036-reorganizar-subpastas-pre-processamento-responsabilidade-unica`

Este contrato fixa como a categorização da Fase 1 se transforma no mapa final da Fase 4 e como os textos são atualizados sem sair do escopo.

## 1. Inventário de migração (Fase 1)

- **MM-01**: o inventário contém todos os 54 arquivos atuais (48 Markdown e 6 JSON), cada um exatamente uma vez (FR-008, FR-009).
- **MM-02**: cada item registra `caminho_atual`, `caminho_novo`, `tipo`, `assunto`, `categoria`, `compartilhado`, `numeral`, `nome`, `hash_conteudo` e `alteracao_permitida` (ver `data-model.md`).
- **MM-03**: a categoria é única por arquivo; referências compartilhadas têm destino comum e exclusivas/arquivos de apoio têm destino na categoria (FR-005, FR-006).
- **MM-04**: os 6 JSON de templates de contrato ficam marcados com `alteracao_permitida = nenhuma` e `hash_conteudo` registrado; o destino pode mudar de pasta, o conteúdo não.
- **MM-05**: a lista de categorias é ordenada pela sequência real do fluxo; o inventário registra a contagem inicial e a distribuição 8/16/19/6/5.
- **MM-06**: cada par `caminho_atual → caminho_novo` é único e serve de fonte única para a movimentação da Fase 3 e para a substituição de tokens da Fase 4.

## 2. Mapa (Fase 4)

O documento do mapa (caminho atual `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md`, sujeito a novo caminho) é a fonte única do inventário e da ordem global.

- **MM-07**: o inventário do mapa lista todos os arquivos do procedimento, cada um uma única vez.
- **MM-08**: a ordem global lista os documentos de execução na ordem real de uso; a contagem inicial de 43 documentos de execução e a contagem final devem ser registradas e conferidas contra a árvore.
- **MM-09**: a contagem de Markdown, a contagem de JSON (6) e a distribuição por subpasta coincidem com os arquivos existentes e com o README (FR-011, SC-006).
- **MM-10**: o mapa cita apenas caminhos existentes; nenhum caminho antigo em uso operacional permanece (FR-010, FR-020).
- **MM-11**: o mapa mantém a seção de regra de manutenção (arquivo novo entra, arquivo removido sai) e a regra de falha com `STOP-ENV-02`.

## 3. Atualização de referências e limite de edição

- **MM-12**: a Fase 4 substitui somente tokens exatos de caminho/referência nos prompts, referências normativas, mensagens de parada e mapa (FR-012).
- **MM-13**: regras, termos, textos normativos, conteúdo de `Paradas` e exemplos não são reescritos; o diff permitido se limita a caminhos e referências.
- **MM-14**: toda referência cruzada aponta para caminho existente ao final da Fase 4; mensagens de parada apontam para o arquivo dono da regra (FR-010, SC-005).
- **MM-15**: specs históricas permanecem intactas e ficam explicitamente excluídas da busca; os únicos registros autorizados a citar caminho antigo são os registros de migração desta spec e os arquivos gerados a partir dela (FR-020, SC-010).
- **MM-16**: o trajeto de busca de caminho antigo em uso operacional é: prompts do procedimento, referências normativas, mapa, README e testes. `graphify-out/`, `target/`, caches de extensão e specs históricas ficam fora (FR-019).

## 4. Sincronização com README e testes

- **MM-17**: README, testes de contrato e verificações que fixam caminho, contagem, listagem, sequência ou distribuição são atualizados no mesmo movimento da reorganização (FR-013).
- **MM-18**: o catálogo de flags, as regras de negócio, os templates de contrato, o pós-processador, os templates Java e a constitution permanecem inalterados (FR-014).

## 5. Verificação

- Comparar inventário de migração com a lista de arquivos do sistema de arquivos: sem sobra nem falta.
- Comparar inventário e ordem global do mapa com a árvore: sem sobra nem falta.
- Buscar tokens de caminho antigo no trajeto de MM-16: 0 resultados em uso operacional.
- Comparar cada prompt antes/depois e autorizar apenas diferenças em tokens de caminho/referência.
- Prova: FR-005 a FR-014, FR-020; SC-001, SC-004 a SC-010.
