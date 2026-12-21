# Contrato: layout do procedimento

**Feature**: `036-reorganizar-subpastas-pre-processamento-responsabilidade-unica`

Este contrato fixa a estrutura de subpastas, a numeração, as regras de destino e a transação de movimentação do procedimento empacotado `src/main/resources/llm-maven-flags-inference/`.

## 1. Subpastas de categoria

- **PL-01**: cada subpasta denota exatamente uma categoria de responsabilidade única.
- **PL-02**: o nome da subpasta é descritivo, em minúsculas, com hífens e sem acento; o prefixo é um numeral de dois dígitos contínuo a partir de `01`, sem lacunas.
- **PL-03**: a ordem numérica das subpastas é a ordem progressiva do fluxo de uso, do início da entrada até o relatório final.
- **PL-04**: os nomes finais das categorias e das subpastas são derivados na Fase 1 e registrados no mapa; nenhum nome é imposto antes da leitura dos 54 arquivos.
- **PL-05**: não existe subpasta vazia após a Fase 3.
- **PL-06**: a pasta de templates de contrato pode mudar de nome, número ou posição; seus 6 JSON mantêm o conteúdo byte a byte idêntico (FR-007).

## 2. Arquivos

- **PL-07**: cada arquivo tem uma única responsabilidade, refletida no nome; o nome usa numeral de dois dígitos, hífen, descrição em minúsculas e extensão preservada (`.md` ou `.json`).
- **PL-08**: a numeração dos arquivos é contínua a partir de `01` dentro de cada subpasta, sem lacunas, e igual à ordem real de uso (FR-004).
- **PL-09**: renomear e renumerar arquivos e subpastas é permitido; nenhum arquivo antigo permanece fora do inventário.
- **PL-10**: referências normativas compartilhadas por mais de uma categoria ficam na subpasta comum; referências normativas exclusivas e arquivos de apoio usados exclusivamente por prompts de uma categoria ficam na subpasta dessa categoria (FR-005, FR-006).
- **PL-11**: os 6 JSON de templates de contrato são exemplos de dados, não prompts; não entram na regra de responsabilidade de prompt nem têm conteúdo editado.
- **PL-12**: as subpastas antigas esvaziadas são removidas após a movimentação; nenhuma cópia de compatibilidade ou atalho é criado (FR-016).

## 3. Transação e rollback

- **PL-13**: antes de mover, validar colisões de destino, inclusive diferenças apenas de maiúsculas/minúsculas em sistema de arquivos insensível a caixa.
- **PL-14**: registrar a transação (origem, destino, hashes, estado) e conferir hashes de conteúdo entre origem e destino.
- **PL-15**: qualquer falha no meio da movimentação, renomeação ou renumeração executa rollback completo: a árvore final é idêntica à anterior, sem estado parcial e sem sobrescrever arquivo (FR-021).
- **PL-16**: subpastas antigas só são removidas depois do sucesso da movimentação; em falha, permanecem como estavam.

## 4. Verificação

- Listar subpastas e arquivos e conferir os padrões `^\d{2}-[a-z0-9-]+$` (subpastas) e numeral contínuo dentro de cada subpasta.
- Conferir que cada subpasta tem apenas arquivos da sua categoria e que nenhuma subpasta está vazia.
- Comparar hashes dos 6 JSON de templates de contrato antes e depois.
- Simular colisão/falha no meio da movimentação e confirmar árvore idêntica à anterior.
- Prova: FR-001 a FR-008, FR-016, FR-021; SC-001 a SC-004, SC-007, SC-012, SC-013.
