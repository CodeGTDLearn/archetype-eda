/speckit.constitution

# Eda Archetype Constitution

## 1. Identidade e propósito

- Nome do projeto: eda-archetype (Eda Archetype).
- O que é: um archetype (molde Maven que gera um projeto a partir de um comando) que cria módulos de API Spring Boot já configurados, com inferência antes do comando, montagem por metadata e ajuste final por script.
- Para quem: o mantenedor do archetype; os times que geram módulos de API; o agente de código que lê o procedimento empacotado de dentro do JAR (arquivo compactado que carrega o artefato e seus recursos).
- Problema que resolve: padronizar a criação de módulos e eliminar a configuração manual repetida de flags (opções que ligam capacidades), contrato e estrutura de pastas.
- Não-objetivos: não é a aplicação final gerada; não executa serviço em produção; não substitui o README nem o procedimento empacotado `llm-maven-flags-inference/`.
- Precedência: constitution > spec > plan > tasks > código; em conflito, emenda primeiro.

## 2. Core Principles (Princípios fundamentais)

Todos os princípios abaixo estão ativos. Nenhum tem status de pendência.

### P1 — Identidade e propósito do gerador

- Regra: Toda mudança preserva o produto como gerador de módulos de API Spring Boot, nunca como aplicação final.
- Porquê: o valor do projeto é gerar módulos padronizados; virar aplicação final descaracteriza o artefato.
- Aplicação: toda feature, todo código e toda decisão de catálogo.
- Violação: feature que adiciona comportamento de aplicação final ao artefato, ou que muda a finalidade declarada.
- Verificação: revisão do README e da constitution no pull request (checklist).
- Fronteira: não impede adicionar flags, templates ou módulos gerados novos.
- Fonte: README.md (seção Mapa das Linhas do Tempo) e constitution anterior (preâmbulo).

### P2 — Precedência da constitution

- Regra: A constitution vale mais que spec, plan, tasks e código; qualquer conflito se resolve por emenda, não por exceção.
- Porquê: sem precedência explícita, cada feature renegocia as regras e o padrão se perde.
- Aplicação: todo ciclo de especificação, planejamento, tarefas e implementação.
- Violação: feature entregue violando um princípio, ou exceção informal registrada fora da constitution.
- Verificação: checklist no `/speckit.analyze` e revisão no pull request.
- Fronteira: não define o conteúdo das specs, que segue o template do Spec Kit.
- Fonte: constitution anterior (Governance) e histórico de pull requests.

### P3 — Fronteira: estilo e workflow delegados

- Regra: A constitution carrega regras duráveis; estilo de código fica com a checagem automática do projeto e workflow do time fica com o `AGENTS.md` (arquivo de instruções do time).
- Porquê: detalhe de formatação e de processo muda rápido e polui um documento de princípios.
- Aplicação: toda mudança de estilo ou de fluxo de trabalho.
- Violação: princípio que descreve indentação, nome de variável ou cerimônia de reunião; ou regra de estilo duplicada aqui e na checagem automática.
- Verificação: checklist (classificação no Gate 3 do Gen Constitution) e revisão.
- Fronteira: não cobre princípio durável que também toque estilo, como nomenclatura de artefato.
- Fonte: README ("o README não é fonte de runtime") e ausência de linter local no repositório.
- Exemplo: Certo — "toda flag nova entra no catálogo e na verificação". Errado — "usar quatro espaços de indentação".

### P4 — Entrega sem defeito conhecido

- Regra: Nenhum defeito conhecido que afete o módulo gerado vai para entrega; build e suítes precisam estar verdes.
- Porquê: o módulo gerado é o produto real do usuário; um defeito no molde se multiplica em todos os projetos criados.
- Aplicação: toda feature, toda correção e toda publicação do artefato.
- Violação: entrega com suíte falhando, fixture quebrada ou defeito conhecido registrado e não corrigido.
- Verificação: CI (integração contínua) com `mvn -B clean install` e suítes; revisão no pull request.
- Fronteira: não define prazo nem prioridade de correção.
- Fonte: `.github/workflows/ci.yml` e constitution anterior (princípio VI).

### P5 — Modularidade por chave de ativação (NÃO NEGOCIÁVEL)

- Regra: Toda capacidade opcional é controlada por uma flag, de forma consistente na entrada, na metadata e no template.
- Porquê: o propósito é gerar variações de um molde; adicionar algo incondicional reintroduz o que o usuário desligou.
- Aplicação: todo recurso novo do archetype e de cada template gerado.
- Violação: recurso que aparece no projeto gerado mesmo com a flag desligada, ou flag que existe só em uma das camadas.
- Verificação: teste automatizado sobre o template renderizado e grep no catálogo de flags.
- Fronteira: não decide o valor padrão da flag.
- Fonte: constitution anterior (princípio I) e suítes de template do projeto.

### P6 — Nomenclatura fixa dos artefatos de extensão (NÃO NEGOCIÁVEL)

- Regra: Todo arquivo que estende o build segue o prefixo e o sufixo fixos da sua categoria.
- Porquê: a montagem seleciona arquivos pelo padrão de nome; um nome fora do padrão é descartado em silêncio.
- Aplicação: fragmentos de catálogo, partes do pós-processador, snippets, variáveis e geradores.
- Violação: arquivo novo que não é lido pelo build, ou arquivo renomeado fora do padrão.
- Verificação: teste automatizado de contagem e de nomenclatura; grep por padrão de nome.
- Fronteira: não define o conteúdo interno do arquivo.
- Fonte: constitution anterior (princípio II) e compositor do pós-processador.
- Exemplo: Certo — `fileset-19-nova-flag.xml`. Errado — `nova-flag.xml`.

### P7 — Código gerado organizado por funcionalidade

- Regra: O código Java gerado é organizado por funcionalidade de domínio, nunca por camada técnica.
- Porquê: coesão alta e baixo acoplamento facilitam manutenção e extração futura do módulo.
- Aplicação: todo template Java e toda pasta criada no módulo gerado.
- Violação: pacote `controllers`, `services` ou `repositories` agrupando assuntos diferentes.
- Verificação: revisão do template e teste de estrutura do módulo gerado.
- Fronteira: não impede pastas técnicas de apoio, como configuração e recursos.
- Fonte: constitution anterior (princípio III) e templates em `archetype-resources/`.
- Exemplo: Certo — `cliente/ClienteController.java`. Errado — `controllers/ClienteController.java`.

### P8 — Reinstalação limpa antes de diagnosticar

- Regra: Antes de concluir que uma mudança no molde "não teve efeito", confirme instalação limpa e build completo do artefato.
- Porquê: artefato em cache desatualizado é o modo de falha recorrente do projeto e gera depuração desperdiçada.
- Aplicação: todo diagnóstico de comportamento do archetype e toda validação de fixture.
- Violação: conclusão tirada de um artefato antigo no repositório local, ou fixture validando versão velha.
- Verificação: CI (ordem instalar antes de testar) e checklist de diagnóstico.
- Fronteira: não se aplica a defeito puramente de código lido na fonte.
- Fonte: constitution anterior (princípio VI) e comentários do workflow de CI.

### P9 — Testes de contrato e regressão

- Regra: Toda mudança entrega verificação automatizada de contrato e de regressão, e nenhuma trava existente pode ser removida sem substituição equivalente.
- Porquê: o projeto já protege contagens, nomes e caminhos com suítes de contrato; remover uma trava abre porta para regressão silenciosa.
- Aplicação: toda feature ou correção que toque procedimento, templates, catálogo ou pós-processador.
- Violação: mudança sem suíte correspondente; trava apagada sem teste que a substitua; suíte que passa por não verificar nada.
- Verificação: teste automatizado na fase de teste e fixtures de integração no CI.
- Fronteira: não exige teste antes do código; a ordem fica com o workflow do time.
- Fonte: suítes `*ContractTest` em `src/test/archetype-post-generate/` e `pom.xml`.
- Exemplo: Certo — trocar asserção de existência por asserção de ausência. Errado — apagar a verificação.

### P10 — Credenciais nunca no repositório (NÃO NEGOCIÁVEL)

- Regra: Nenhuma credencial ou segredo entra no repositório; valores sensíveis vêm de fora do código.
- Porquê: vazamento de segredo compromete o projeto e quem o usa.
- Aplicação: todo código, template, exemplo, fixture e configuração.
- Violação: senha, token ou chave em arquivo versionado, em exemplo de contrato ou em variável de template com valor real.
- Verificação: scanner de segredos no CI e revisão de segurança no pull request.
- Fronteira: não define qual cofre será usado.
- Fonte: constitution anterior (princípio V) e `.gitignore` com `.env`.
- Exemplo: Certo — `${DB_PASSWORD}` lido do ambiente. Errado — senha escrita no `application.properties`.

### P11 — Dado mínimo e binding duplo de configuração

- Regra: O contrato carrega só o dado necessário, sem dado pessoal real; toda configuração externalizada é oferecida em variante imutável e variante mutável, cada uma testada.
- Porquê: menos dado significa menos risco, e o padrão de duas variantes já é o que o projeto gera e testa.
- Aplicação: schema do contrato, exemplos de contrato e templates de configuração.
- Violação: exemplo com dado pessoal real; configuração oferecida em uma única forma.
- Verificação: checklist de contrato, revisão e teste automatizado do binding.
- Fronteira: não decide política de retenção, que pertence ao módulo gerado.
- Fonte: constitution anterior (princípio IV) e templates de contrato e propriedades.
- Exemplo: Certo — exemplo com "Maria Silva" fictícia. Errado — CPF ou e-mail de pessoa real.

### P12 — Desempenho só com prova

- Regra: Limite de desempenho só é declarado com teste ou métrica que o prove; sem prova, nenhum número global é inventado.
- Porquê: meta sem medição vira promessa falsa e bloqueia trabalho sem ganho.
- Aplicação: toda feature que cite velocidade, carga ou tempo de build.
- Violação: número declarado sem teste; meta global criada sem evidência; orçamento de build estourado sem registro.
- Verificação: CI (tempo de build) e revisão do número declarado.
- Fronteira: não exige teste de carga em toda feature.
- Fonte: specs 014 e 015 ("a feature não define meta de performance própria").

### P13 — Faseamento declarado

- Regra: Toda feature declara na spec se é faseada ou não faseada, com justificativa; quando faseada, cada fase é implementável, testável e demonstrável isoladamente, e a Fase 1 é o MVP (menor fatia que entrega valor de ponta a ponta).
- Porquê: faseamento implícito produz fases artificiais, dependências escondidas e paradas sem entrega.
- Aplicação: specify, plan, tasks e implement de toda feature.
- Violação: spec sem declaração; fase que só testa, documenta ou refatora; fase que depende de fase ainda não entregue; fase sem resultado mensurável e critérios de aceite.
- Verificação: revisão da spec, do plan e do tasks; checklist no `/speckit.analyze`.
- Fronteira: não define o tamanho da fase.
- Fonte: specs 014 e 015 e diretriz de faseamento do Gen Specify.
- Exemplo: Certo — "User Story 1 - Fase 1 — Cadastro (Priority: P1)". Errado — "Etapa 1: ajustes".

### P14 — Revisão e documentação de feature

- Regra: Toda feature entrega spec, plan e tasks coerentes com o código, e passa por revisão em pull request antes de entrar na linha principal.
- Porquê: artefatos divergentes enganam quem chega depois, e revisão é a única barreira antes do merge.
- Aplicação: todo ciclo de feature.
- Violação: código sem spec ou com spec que descreve outra coisa; merge sem revisão.
- Verificação: checklist de pull request e revisão.
- Fronteira: não define prazo de revisão nem número de aprovadores, tratados na governança.
- Fonte: histórico do Git com pull requests #11 e #12 e specs versionadas.

### P15 — Dependências justificadas e fixadas

- Regra: Toda dependência ou ferramenta nova é justificada e tem a versão travada.
- Porquê: versão solta quebra o build sem aviso e justificativa ausente vira dependência órfã.
- Aplicação: todo `pom.xml`, plugin e biblioteca de teste.
- Violação: dependência sem justificativa; versão sem número fixo; plugin resolvido por versão implícita.
- Verificação: revisão de dependências no pull request e `pom.xml` como lockfile (registro travado de versões).
- Fronteira: não proíbe atualizar versão, desde que justificada e verificada.
- Fonte: `pom.xml` com versões fixas e constitution anterior (Technology Stack).
- Exemplo: Certo — `velocity-engine-core` 2.4.1 com comentário de motivo. Errado — dependência sem versão.

### P16 — Ambientes com as mesmas regras

- Regra: Desenvolvimento, integração contínua e publicação do artefato seguem as mesmas regras de build e teste.
- Porquê: comando diferente no CI esconde falha que aparece na máquina do mantenedor, e vice-versa.
- Aplicação: todo comando de build, execução de suíte e instalação do artefato.
- Violação: CI com passos que pulam suíte; build local sem o comando do CI; artefato publicado a partir de build diferente.
- Verificação: CI e checklist de publicação.
- Fronteira: não cobre infraestrutura da máquina de cada pessoa.
- Fonte: `.github/workflows/ci.yml` (mesmo `mvn -B clean install`) e `pom.xml`.

### P17 — Governança completa de emenda

- Regra: Emenda exige aprovação do mantenedor, revisão registrada, verificação de conformidade e entrada no histórico; não existe exceção informal.
- Porquê: regra sem dono e sem registro é regra que ninguém segue.
- Aplicação: toda alteração deste documento.
- Violação: princípio alterado sem registro; exceção aplicada só na conversa; emenda sem justificativa.
- Verificação: revisão do histórico de emendas e checklist de conformidade.
- Fronteira: não cobre decisões de feature, que pertencem à spec.
- Fonte: constitution anterior (Governance) e ausência de CODEOWNERS e de proteção de branch no repositório.

### P18 — Versão semver com justificativa

- Regra: A constitution usa versionamento semântico (`MAJOR.MINOR.PATCH`), toda emenda registra a data e a justificativa do aumento.
- Porquê: número de versão sem motivo não informa o impacto da mudança.
- Aplicação: toda emenda e toda reescrita.
- Violação: versão repetida com conteúdo novo; aumento sem justificativa; data ausente.
- Verificação: revisão da linha de versão e do histórico de emendas.
- Fronteira: não define versionamento do artefato Maven, que segue o `pom.xml`.
- Fonte: constitution anterior (Governance, regras de incremento).

## 3. Restrições adicionais

- Credenciais: aplicar P10; segredo fica em cofre (serviço que guarda segredos) ou em variável de ambiente; o código contém apenas o nome da variável; se vazar, revogue e troque imediatamente.
- Stack declarada: Java 17, Maven 3.9.16, Spring Boot 4.0.0 nos módulos gerados, Logback com pilha de log opcional, Spring Security com autenticação por token, validação Jakarta e JUnit 5. Mudar qualquer item exige emenda.
- Ambiente: as mesmas regras valem para desenvolvimento, integração contínua e publicação; a única diferença é onde o artefato é instalado.
- Caminho único do procedimento: o procedimento vive só em `llm-maven-flags-inference/`, com 19 arquivos em quatro subpastas; nenhum caminho alternativo ou atalho de compatibilidade é criado.
- Arquivos gerados: `target/` e `graphify-out/` são saída de build e não são editados à mão.
- Estrutura: um repositório, um projeto e uma constitution; não há regra local por serviço.

## 4. Fluxo de desenvolvimento e gates

- Faseamento declarado: toda feature declara na spec se é faseada ou não faseada, com justificativa.
- Quando faseada:
  - Cada fase é implementável, testável e demonstrável isoladamente.
  - A Fase 1 é o MVP: a menor fatia que entrega valor de ponta a ponta.
  - Cada fase declara objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite.
  - Nenhuma fase depende de uma fase que ainda não foi entregue.
  - Não crie fase só para testes, documentação ou refatoração.
  - Feature atômica usa "Fase única".
- Quando não faseada:
  - A spec declara o motivo; o plan produz um plano técnico único; o tasks não cria fases artificiais.
- O faseamento declarado aparece no specify, no plan, no tasks e no implement.
- No implement, o faseado para a cada fase e pergunta a próxima; o não faseado executa tudo em uma vez.
- clarify: use antes do plan quando houver ambiguidade crítica de requisito.
- checklist: use antes do implement para validar requisitos e critérios de aceite.
- analyze: use após o tasks e antes do implement para cruzar spec, plan e tasks.
- Revisão: toda feature entra por pull request com revisão do mantenedor.

## 5. Mapa de princípios

| ID | Parte | Princípio | Regra | Verificação | Fronteira | Fonte |
|---|---|---|---|---|---|---|
| P1 | Identidade | Propósito do gerador | Preservar o produto como gerador de módulos | Revisão e checklist | Não limita flags novas | README |
| P2 | Identidade | Precedência | Constitution acima de spec, plan, tasks e código | Checklist no analyze | Não define conteúdo da spec | Governance anterior |
| P3 | Identidade | Fronteira | Estilo e workflow delegados | Checklist e revisão | Não cobre nomenclatura de artefato | README |
| P4 | Qualidade | Sem defeito conhecido | Build e suítes verdes na entrega | CI e revisão | Não define prazo | CI |
| P5 | Qualidade | Modularidade por flag | Toda capacidade opcional tem flag nas três camadas | Teste e grep | Não decide valor padrão | Princípio I |
| P6 | Qualidade | Nomenclatura fixa | Artefato segue prefixo e sufixo da categoria | Teste e grep | Não define conteúdo | Princípio II |
| P7 | Qualidade | Código por funcionalidade | Pacote por domínio, não por camada | Revisão e teste | Aceita pasta técnica de apoio | Princípio III |
| P8 | Qualidade | Reinstalação limpa | Instalar antes de diagnosticar | CI e checklist | Não cobre defeito de fonte | Princípio VI |
| P9 | Testes | Contrato e regressão | Toda mudança tem verificação e trava substituída | Teste e fixtures | Não exige teste antes do código | Suítes de contrato |
| P10 | Segurança | Credenciais fora do repositório | Segredo só por cofre ou ambiente | Scanner e revisão | Não define o cofre | Princípio V |
| P11 | Dados | Dado mínimo e binding duplo | Só dado necessário e duas variantes de configuração | Checklist, revisão e teste | Não define retenção | Princípio IV |
| P12 | Desempenho | Limite só com prova | Número de desempenho exige teste ou métrica | CI e revisão | Não exige teste de carga sempre | Specs 014 e 015 |
| P13 | Processo | Faseamento declarado | Declarar faseado ou não, com MVP na Fase 1 | Revisão e checklist | Não define tamanho da fase | Specs 014 e 015 |
| P14 | Processo | Revisão e documentação | Artefatos coerentes e pull request revisado | Checklist e revisão | Não define prazo | Git log |
| P15 | Processo | Dependências fixadas | Justificar e travar versão | Revisão e pom | Permite atualizar com justificativa | pom.xml |
| P16 | Operação | Ambientes iguais | Mesmas regras em dev, CI e publicação | CI e checklist | Não cobre máquina local | CI |
| P17 | Governance | Emenda completa | Aprovação, revisão, conformidade e histórico | Histórico e checklist | Não cobre decisão de feature | Governance anterior |
| P18 | Governance | Versão semver | Versão com data e justificativa | Linha de versão | Não versiona o artefato Maven | Governance anterior |

## 6. Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde que gera um projeto a partir de um comando. | Seção 1 e P1 |
| JAR | Arquivo compactado que carrega o artefato e seus recursos. | Seção 1 e P8 |
| Flag | Opção que liga ou desliga uma capacidade do módulo gerado. | P5 |
| Metadata | Arquivo que declara as flags e a estrutura do molde. | P5 e P6 |
| Contrato | Objeto JSON que descreve os dados que o módulo entrega. | P11 |
| Fixture | Projeto de teste gerado para provar o molde. | P9 e P16 |
| Suíte | Script de verificação que falha o build quando uma regra é violada. | P4 e P9 |
| CI | Integração contínua: robô que roda build e testes a cada mudança. | P4 e P16 |
| Linter | Ferramenta que checa estilo e erros simples. | P3 |
| AGENTS.md | Arquivo com as instruções de workflow do time. | P3 |
| Pull request | Pedido de revisão e entrada de uma mudança. | P14 e P17 |
| Semver | Versionamento em três números: maior, menor e correção. | P18 |
| Cofre | Serviço que guarda segredos e os entrega ao código. | P10 e seção 3 |
| Binding | Ligação entre arquivo de configuração e objeto do código. | P11 |
| MVP | Menor entrega que já tem valor completo. | P13 |
| Fase | Fatia de uma feature que pode ser entregue sozinha. | P13 e seção 4 |
| Lockfile | Registro travado das versões usadas. | P15 |
| Scanner de segredos | Busca automática de senhas e chaves no código. | P10 |
| Pós-processador | Script que ajusta pastas e arquivos depois da geração. | P6 e P7 |

## 7. Governance (Governança)

- Precedência: a constitution vale mais que spec, plan, tasks e código.
- Conflito: se uma feature precisa violar a constitution, a constitution é emendada antes; não se cria exceção.
- Aprovação: o mantenedor único do repositório aprova a emenda.
- Revisão: o mantenedor revisa a emenda no pull request, sem prazo fixo.
- Conformidade: CI verde e revisão de conformidade nas quatro áreas do build (metadata, recursos do molde, pós-processador e procedimento empacotado).
- Histórico de emendas:

| Data | Versão | Autor | Mudança |
|---|---|---|---|
| 2026-09-23 | 1.0.0 | Mantenedor | Ratificação inicial. |
| 2026-11-30 | 2.0.0 | Mantenedor | Reescrita completa: remove pendência de aprovação, fixa mantenedor único, acrescenta faseamento declarado, testes de contrato, ambiente, dependências e desempenho. |

## 8. Metadiretrizes para o Constitution (não são requisitos do produto)

Critério de linguagem e didática (obrigatório):
- Leitor-alvo: estudante do 1º ano de Engenharia da Computação que não conhece o projeto; profissional recém-chegado à empresa; pessoa sem experiência em engenharia de software.
- Use linguagem simples, direta e objetiva; frases curtas; voz ativa.
- Explique cada termo técnico entre parênteses na primeira ocorrência, em linguagem popular e em uma frase.
- Não repita a explicação nas ocorrências seguintes; use o termo sem parênteses.
- Expanda cada sigla na primeira ocorrência.
- Inclua um exemplo curto em todo termo abstrato.
- Inclua a seção "Glossário" com a tabela Termo | Explicação simples | Onde aparece.
- A definição do glossário é a mesma da primeira ocorrência; o glossário é referência, não repetição no corpo.
- Gere a constitution do projeto eda-archetype em português, com no máximo 350 linhas.
- Organize em partes de leitura, nesta ordem: Parte 1 — Identidade e Propósito; Parte 2 — Core Principles; Parte 3 — Restrições Adicionais; Parte 4 — Fluxo de Desenvolvimento e Gates; Parte 5 — Mapa de Princípios; Parte 6 — Glossário; Governance.
- Use o template de constitution resolvido pelo comando (`.specify/templates/constitution-template.md`); não assuma um caminho fixo.
- Mantenha os títulos canônicos "Core Principles" e "Governance".
- Todos os princípios estão ativos; não crie status de pendência.
- Não use marcadores de pendência nem palavras de adiamento como conteúdo.
- Cada princípio tem regra, porquê, aplicação, violação, verificação, fronteira e fonte.
- Cada verificação usa um mecanismo do catálogo: CI, lint, type check, teste, grep, checklist, revisão, runtime, scanner de segredos ou lockfile.
- Inclua a linha final: **Version**: 2.0.0 | **Last Amended**: 2026-11-30.
- Não inclua "Ratified".
- Não sincronize templates de spec, plan ou tasks.
- Não execute pedidos de implementação; liste-os em Next Actions.
- Se a constitution existente tiver marcador de pendência, resolva ou remova antes de gravar.
- Não copie constitution pronta da internet; use apenas as respostas e as evidências deste projeto.
- Não inclua regra detalhada de estilo; aponte a checagem automática como fonte de verdade.
- Não inclua workflow humano detalhado; aponte o AGENTS.md como fonte de verdade.
- Se uma informação crítica faltar, pare e informe; não grave placeholder.

Next Actions (fora da constitution):
- Remover o redirect legado e atualizar as quatro suítes de contrato — feature descrita no Gen Specify.
- Configurar linter ou checagem de estilo, hoje ausente no repositório.
- Publicar ou manter o AGENTS.md do time com o workflow detalhado.
- Registrar as specs 014 e 015 como origem das regras de renomeação e de faseamento.

**Version**: 2.0.0 | **Last Amended**: 2026-11-30