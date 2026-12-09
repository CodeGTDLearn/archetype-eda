# Research: Remoção do Mecanismo de Autenticação JWT do Archetype

**Feature**: `024-remover-mecanismo-autenticacao-jwt`
**Spec**: [spec.md](./spec.md)
**Date**: 2026-12-08
**Status**: Completo; nenhuma lacuna em aberto.

## Contexto

O archetype mantém uma capacidade opcional de autenticação JWT. A remoção envolve o catálogo, o fileset das chaves, os fragmentos do pós-processador, as classes Java, as chaves, a configuração, as dependências, os testes, as fixtures, a documentação e o procedimento empacotado. A spec fixou seis fases de verificação, 34 flags, 17 filesets, 61 fragmentos, 108 templates e 45 suítes, preservando `AdminCredentials` e `admin_credentials.*`.

## D1 — Fases de verificação, não builds independentes

**Decision**: as seis fases são fatias de verificação; o build completo fecha na Fase 6. A Fase 1 é o MVP.

**Rationale**: a remoção é um bloco atômico; qualquer subconjunto deixa a suíte vermelha. A spec registrou a decisão na clarificação Q2.

**Alternatives considered**:
- Build verde em cada fase: rejeitado porque exigiria reordenar ou fundir fases e preparar testes antes da remoção.
- Fase única: rejeitado porque a spec foi aprovada com seis fases de verificação.

## D2 — Manter o exemplo administrativo

**Decision**: manter `AdminCredentials` e `admin_credentials.properties/.yml`; remover `AuthenticationCredentials` e os arquivos de credenciais exclusivos do JWT.

**Rationale**: a fixture `custom-attributes` usa `AdminCredentials` como tipo de exemplo; remover a classe quebraria a fixture sem relação com o JWT.

**Alternatives considered**:
- Remover toda a pasta `config/properties/credentials`: rejeitado porque quebra `custom-attributes` e o teste de importação de configuração.
- Manter `AuthenticationCredentials`: rejeitado porque não tem consumidor e é exclusivo do JWT.

## D3 — Renumerar apenas os filesets

**Decision**: remover `fileset-15` e renumerar `16→15`, `17→16`, `18→17`. Manter as lacunas de `property-`, `variables-` e `snippet-`.

**Rationale**: `FilesetConsistencyTest` exige a sequência contígua; nenhum teste exige contiguidade nas outras categorias.

**Alternatives considered**:
- Manter a lacuna no fileset: rejeitado porque o teste de contiguidade falha.
- Renumerar todas as categorias: rejeitado porque amplia a diff sem necessidade.

## D4 — A flag removida é ignorada

**Decision**: quando o operador informa a flag JWT removida, a geração continua e o módulo nasce sem JWT. Não criar um novo caminho de erro.

**Rationale**: a spec registrou a decisão na clarificação Q3; o comportamento de flag desconhecida é o existente.

**Alternatives considered**:
- Falhar com mensagem clara: rejeitado porque adiciona um caminho de validação novo para uma flag que não existe.
- Registrar aviso no relatório: rejeitado porque amplia o escopo do pós-processador.

## D5 — Exceção consciente à constitution

**Decision**: não emendar a constitution; registrar a remoção do JWT como exceção consciente no Constitution Check e no Complexity Tracking.

**Rationale**: a spec registrou a decisão na clarificação Q1; a emenda ampliaria o escopo e exigiria um ciclo de governança não solicitado.

**Alternatives considered**:
- Emendar a constitution: rejeitado pelo escopo e pela governança.
- Ignorar o conflito: rejeitado porque a constitution é vinculante e o conflito precisa ficar registrado.

## D6 — Atualizar as suítes existentes

**Decision**: remover a suíte de autenticação, ajustar as suítes afetadas e as fixtures no lugar; não criar suítes novas.

**Rationale**: a remoção muda contadores e artefatos verificados; criar suítes novas ampliaria o runner e a manutenção.

**Alternatives considered**:
- Criar uma suíte nova para a ausência: rejeitado porque duplica guardas existentes.
- Não ajustar as suítes: rejeitado porque o build fica vermelho.

## D7 — Documentação e procedimento

**Decision**: atualizar o README para 34/17/61 e trocar o exemplo do procedimento por uma flag existente; manter roadmap, seção histórica, specs antigas e grafo intactos.

**Rationale**: a documentação atual precisa refletir o artefato; o material histórico não é fonte de runtime.

**Alternatives considered**:
- Reescrever todo o README: rejeitado porque amplia a diff e o risco.
- Remover o exemplo do procedimento: rejeitado porque o procedimento precisa de um exemplo válido.

## D8 — Layout do pacote gerado

**Decision**: remover o pacote `config/authentication/` inteiro e `AuthenticationCredentials.java`; manter `AdminCredentials.java` em `config/properties/credentials/`.

**Rationale**: o pacote de autenticação é exclusivo do JWT; o exemplo administrativo é reutilizado por fixture.

**Alternatives considered**:
- Manter as classes de autenticação sem uso: rejeitado porque o mecanismo continuaria no JAR.
- Mover `AdminCredentials` para outro pacote: rejeitado porque muda o tipo usado pela fixture.

## D9 — Compatibilidade e dependências

**Decision**: manter Java 17/21, Spring Boot 4.0.0 e as dependências atuais; não adicionar biblioteca.

**Rationale**: a feature remove código e configuração; não precisa de nova dependência nem de mudança de stack.

**Alternatives considered**:
- Adicionar uma biblioteca de validação de flags: rejeitado por dependência desnecessária.
- Trocar a versão do Spring Boot: rejeitado porque amplia o escopo e o risco.

## D10 — Verificação por contadores e busca

**Decision**: verificar a remoção por contadores (34/17/61/108/45 e 26/29), pela busca de termos no escopo atual e pelos quatro comandos de aceite.

**Rationale**: os contadores são as guardas existentes; a busca cobre referências órfãs; os comandos provam o build e o JAR.

**Alternatives considered**:
- Verificar apenas por inspeção manual: rejeitado porque não é repetível.
- Verificar apenas pelo build: rejeitado porque uma referência textual pode sobreviver sem quebrar o build.
