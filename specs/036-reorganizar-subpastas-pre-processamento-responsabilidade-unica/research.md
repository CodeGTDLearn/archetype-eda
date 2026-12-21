# Research: Reorganização das Subpastas do Procedimento de Inferência

**Feature**: `036-reorganizar-subpastas-pre-processamento-responsabilidade-unica` | **Date**: 2026-12-21

Este documento registra as decisões técnicas da reorganização do procedimento empacotado `src/main/resources/llm-maven-flags-inference/`. Não há lacunas abertas no Technical Context: os campos foram preenchidos a partir da spec, da constitution e do repositório.

## R1 — Categorização derivada da leitura dos arquivos

**Decisão**: as categorias finais, a quantidade de subpastas e os nomes das subpastas são derivados na Fase 1, lendo os 54 arquivos atuais (48 Markdown e 6 JSON) e classificando cada prompt, referência normativa e arquivo de apoio em exatamente uma categoria. O inventário categorizado registra, por arquivo: caminho atual, assunto único, categoria proposta, novo nome e nova numeração. A lista de categorias é ordenada pela sequência real do fluxo de uso.

**Rationale**: a spec e a demanda pedem checar e categorizar as cinco subpastas antes de mover; fixar nomes de subpastas de antemão contrariaria a regra de derivar a categorização do conteúdo real. O exemplo citado na demanda (gerenciamento de módulos, com os prompts de modulação/módulos e seus arquivos de apoio exclusivos) orienta a criação de uma categoria própria, mas não fecha a lista inteira de categorias.

**Alternativas consideradas**:
- Fixar agora uma lista de nomes de subpastas: rejeitada porque os nomes dependem da leitura dos 54 arquivos e a spec manda derivar na Fase 1.
- Manter as cinco subpastas atuais e apenas trocar nomes de arquivos: rejeitada porque o problema central é a subpasta não denotar a responsabilidade da categoria.
- Criar uma subpasta por arquivo: rejeitada porque a categoria deve agrupar arquivos de mesma responsabilidade, não isolar cada arquivo.

## R2 — Numeração progressiva de subpastas e arquivos

**Decisão**: toda subpasta e todo arquivo usam numeral de dois dígitos, contínuo a partir de `01`, sem lacunas, alinhado à ordem real de uso. A numeração dos arquivos reinicia em `01` dentro de cada subpasta; a ordenação global continua no mapa. Nomes usam minúsculas, hífens e texto descritivo, preservando a convenção do procedimento.

**Rationale**: a spec define a ordem progressiva como contínua, de dois dígitos e sem lacunas (SC-003, FR-004); a convenção atual do procedimento já usa `NN-nome-descritivo`. Reiniciar a numeração por subpasta mantém a leitura local previsível e evita numerais de três dígitos.

**Alternativas consideradas**:
- Numeração global única para todos os arquivos: rejeitada porque qualquer inserção em uma subpasta obrigaria a renumerar todas as seguintes.
- Permitir lacunas ou números sem dois dígitos: rejeitada pela regra objetiva de numeração progressiva da spec.
- Numeração hexadecimal ou alfabética: rejeitada por não seguir a convenção existente.

## R3 — Regras de destino: compartilhado, exclusivo e templates de contrato

**Decisão**: referências normativas compartilhadas por mais de uma categoria ficam em subpasta comum; referências normativas exclusivas de uma categoria vão para a subpasta dessa categoria. Arquivos de apoio usados exclusivamente por prompts de uma categoria acompanham essa categoria. Os 6 JSON de `04-templates-de-contrato/` mantêm o conteúdo intacto; o nome, o número e a posição da pasta podem mudar, desde que as referências ao caminho novo sejam atualizadas.

**Rationale**: a spec separa referências compartilhadas das exclusivas e trata os 6 JSON como exemplos de dados, não como prompts. Manter o conteúdo dos JSON sem edição preserva os contratos de exemplo; permitir renomear/renumerar a pasta evita uma exceção artificial na ordem progressiva.

**Alternativas consideradas**:
- Colocar todas as referências normativas na subpasta comum, mesmo as exclusivas: rejeitada porque a categoria exclusiva deve acompanhar o prompt que a usa.
- Fixar `04-templates-de-contrato/` no mesmo nome e número: rejeitada porque a spec permite ajustar nome ou número desde que o conteúdo fique intacto.
- Mover/template JSON como prompts: rejeitada porque são exemplos de dados com responsabilidade própria.

## R4 — Atualização de referências e limite de edição textual

**Decisão**: a atualização usa um mapa antigo → novo derivado do inventário da Fase 1. A Fase 4 substitui apenas tokens exatos de caminho e referência nos prompts, referências normativas, mensagens de parada e no mapa. Nenhuma regra, termo ou texto normativo é reescrito. O mapa é reescrito com todos os arquivos, uma vez cada, na ordem real, com contagem e distribuição finais. Specs históricas ficam intactas e fora da busca; registros de migração desta spec são a única exceção autorizada.

**Rationale**: a spec restringe a edição dos prompts a caminhos e referências (FR-012) e proíbe caminhos antigos em uso operacional (FR-020); a substituição por token exato evita alterações semânticas. Excluir specs históricas e saídas geradas evita falsos positivos na busca.

**Alternativas consideradas**:
- Reescrever os prompts para melhorar redação: rejeitada porque está fora de escopo.
- Atualizar referências por busca textual ampla: rejeitada pelo risco de trocar texto normativo ou caminhos parecidos.
- Atualizar specs históricas: rejeitada pela decisão de esclarecimento (somente prompts, mapa, README e testes).

## R5 — Movimentação transacional e rollback completo

**Decisão**: antes de mover, validar colisões de nome (incluindo colisões apenas por maiúsculas/minúsculas em sistemas de arquivos insensíveis a caixa). A movimentação registra a transação (origem, destino, hash do conteúdo, estado) e aplica primeiro a árvore de destino; em qualquer erro no meio do caminho, executar rollback completo restaurando a árvore anterior, sem deixar estado parcial e sem sobrescrever arquivo. Subpastas antigas vazias são removidas apenas após a movimentação bem-sucedida; nenhuma cópia de compatibilidade é criada.

**Rationale**: a spec exige rollback completo em falha (FR-021, SC-013). Validar colisões antes e registrar hashes torna a reversão verificável e evita perda de conteúdo.

**Alternativas consideradas**:
- Parada no primeiro conflito mantendo o que já foi movido: rejeitada pelo esclarecimento de rollback completo.
- Cópia de compatibilidade dos caminhos antigos: rejeitada por FR-016.
- Continuar após um conflito pulando o arquivo: rejeitada porque deixaria o procedimento inconsistente.

## R6 — Verificação, não regressão e JAR instalado

**Decisão**: a validação usa as verificações existentes do projeto e os cenários de geração já existentes; não cria suíte nova nem dependência nova. A ordem de verificação é: (1) conferir mapa, árvore, numeração, hashes dos 6 JSON e referências; (2) executar `mvn -B clean test`; (3) reinstalar com `mvn -B clean install "-Darchetype.test.skip=true"` e checar o JAR instalado (árvore nova, zero caminho antigo em uso operacional), incluindo o passo opcional `mvn -B test "-Deda.verify.installed.jar=true"`; (4) comparar o resultado de geração para a mesma spec e as mesmas flags antes e depois; (5) confirmar catálogo, regras de negócio, pós-processador e constitution inalterados.

**Rationale**: a spec pede prova de não regressão e validação do JAR instalado (FR-015, FR-018, FR-022). O projeto já tem runner Groovy, suítes de contrato, fixtures e checagem de JAR instalado no CI; reutilizá-los evita novas ferramentas. O Princípio VI da constitution exige reinstalação limpa antes de concluir que a mudança não teve efeito.

**Alternativas consideradas**:
- Criar um novo framework de testes: rejeitada por custo e por duplicar cobertura existente.
- Validar apenas a árvore de origem sem reinstalar o JAR: rejeitada porque a aceitação pede o JAR instalado.
- Comparar apenas por revisão manual: rejeitada por não ser repetível.

## R7 — Ferramentas e impacto no código de produto

**Decisão**: a implementação usa operações de sistema de arquivos e substituição textual determinística, sem criar código de produto novo e sem alterar `src/main/groovy/`, `src/main/resources/META-INF/archetype_post_generate_*`, `src/main/resources/archetype-resources/` ou o catálogo de flags. Scripts auxiliares, se usados, ficam fora do artefato entregue e não adicionam dependências ao `pom.xml`.

**Rationale**: a feature é de reorganização de conteúdo empacotado em `src/main/resources/llm-maven-flags-inference/`; alterar o compositor, o pós-processador ou os templates gerados expandiria o escopo e violaria FR-014.

**Alternativas consideradas**:
- Criar uma ferramenta de reorganização versionada em `src/main`: rejeitada por criar código de produto não pedido e exigir manutenção futura.
- Alterar o pós-processador para lidar com caminhos: rejeitada porque o pós-processador não participa da leitura do procedimento empacotado.

## R8 — Governança, escopo e rastreabilidade

**Decisão**: manter a constitution inalterada; nenhuma violação dos Princípios I a VI e da Technology Stack. Não ler segredos nem pastas de build. O trajeto de busca de caminhos antigos e de alterações se limita a prompts do procedimento, mapa, README e testes; specs históricas, `graphify-out/`, `target/` e registros de migração desta spec ficam fora. A identidade da feature permanece `036-reorganizar-subpastas-pre-processamento-responsabilidade-unica`.

**Rationale**: segue a spec, o Constitution Check e o princípio de escopo cirúrgico do projeto.

**Alternativas consideradas**:
- Emendar a constitution: rejeitada porque não há conflito real com os princípios atuais.
- Atualizar documentação histórica e saídas geradas: rejeitada por estar fora do trajeto operacional.
