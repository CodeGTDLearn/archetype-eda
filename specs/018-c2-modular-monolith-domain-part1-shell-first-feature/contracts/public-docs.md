# Contrato: documentação pública

**Feature**: `018-c2-modular-monolith-domain-part1-shell-first-feature`
**Escopo**: Fase 1 — shell C2 + primeira funcionalidade
**Fonte**: [spec.md](../spec.md) (FR-013, SC-008), [research.md](../research.md) (D10)

## 1. Regra

O `README.md` é o contrato público lido por mantenedores e operadores. Depois da Fase 1, ele não pode:

- tratar C1/C2 como decisão posterior;
- dizer que o archetype "gera um app por execução" sem qualificar a topologia;
- publicar caminhos antigos de autenticação, configuração ou testes.

A atualização é cirúrgica: **quatro pontos**, sem reescrever o README inteiro.

## 2. Ponto 1 — C2 como topologia inicial

**Onde**: `Modularização da Aplicação §1) Metodologia: monolito modular`.

**Texto atual** (linhas 753–756 e 766):

- "Um app = um Application Name = um Artifact ID = um jar."
- "N entidades = N pacotes de domínio dentro do mesmo app."
- "O archetype gera um app por execução. A divisão em N bibliotecas (C1) ou N pacotes (C2) é decisão posterior."
- "C1 e C2 são topologias de monolito modular. O archetype atual gera um app; a divisão em N bibliotecas ou N pacotes é decisão posterior."

**Alvo**:

- Manter as duas primeiras linhas.
- Substituir as duas últimas por uma afirmação explícita:
  - **C2 é a topologia inicial**: uma aplicação, um `pom.xml`, a infraestrutura compartilhada uma vez e a primeira funcionalidade como pacote.
  - **C1 é extração futura**: cada parte vira uma biblioteca Maven; não é o que esta geração produz.
- Não declarar MVP e não prometer a Fase 2.

**Asserção nova** em `ReadmeConsistencyTest`:

```text
a seção de modularização contém "C2" e "topologia inicial"
a seção de modularização contém "C1" e "extração futura"
a seção de modularização NÃO contém "decisão posterior"
```

## 3. Ponto 2 — pacote base como prefixo

**Onde**: `Os nomes que não são a mesma coisa` e `Regras de inferência do pacote`.

**Texto atual**:

- A tabela já define `Package Base` como "prefixo dos pacotes; vira `groupId` e `package`" e `Entity Package` como "sufixo do pacote da entidade".
- As regras já dizem "Pacote da entidade = `PACKAGE BASE + "." + entity_package_name`".

**Alvo**:

- Explicitar que o pacote base é o prefixo de **duas** partes:
  - o núcleo compartilhado: `<PACKAGE BASE>/...` (entrada, `config/authentication`, `config/properties`, `config/routes`);
  - a funcionalidade: `<PACKAGE BASE>.<entity_package_name>` (entidade, CRUD, autenticação vinculada, testes de contrato).
- Reforçar que `PACKAGE BASE` nunca termina em `.<entity_package_name>` (STOP-IN-05).
- Não mudar as regras de derivação nem os exemplos Pet Shop/Clínica.

**Asserção nova**:

```text
a seção de nomes contém "<PACKAGE BASE>" e "núcleo compartilhado"
a seção de nomes contém "<PACKAGE BASE>.<entity_package_name>" e "funcionalidade"
```

## 4. Ponto 3 — núcleo e funcionalidade

**Onde**: nova subseção curta `### 2.1) Núcleo e funcionalidade`, entre `### 2) Os nomes...` e `### 3) Regras de inferência do pacote`.

**Conteúdo mínimo**:

```text
<PACKAGE BASE>/
├── ApiStarter.java                  # 1 entrada, cobre a aplicação
├── config/
│   ├── authentication/              # 4 peças genéricas
│   ├── properties/                  # binding + credenciais
│   └── routes/                      # definições compartilhadas
└── <entity_package_name>/           # 1 funcionalidade
    ├── <Entity>.java + CRUD
    ├── <Entity>AuthenticationRepository.java
    ├── <Entity>UserDetails.java
    └── <Entity>UserDetailsService.java
```

Regras a publicar:

- O CRUD, seus controllers e endpoints ficam na funcionalidade.
- A configuração e as definições de rotas compartilhadas ficam no núcleo.
- A autenticação tem 4 peças genéricas no núcleo e 3 vinculadas à entidade na funcionalidade.
- A funcionalidade **não** tem pasta `config/`.
- A pasta de rotas chama-se `routes` e o pacote é `<PACKAGE BASE>.config.routes`.
- Com `enable_jwt_authentication=false`, as 7 peças e as 2 chaves não existem.

Atualizar também o efeito da opção em `Flags do mvn archetype:generate → 4. Segurança`:

**Atual** (linha 2771):

> quando `false`, o pós-processador **deleta** a pasta `authentication/` (dentro de `<Entity>/config/`) e os arquivos `security/appJwt.key` e `security/appJwt.pub`.

**Alvo**:

> quando `false`, o pós-processador **deleta** a pasta `<PACKAGE BASE>/config/authentication/`, os arquivos `<Entity>AuthenticationRepository.java`, `<Entity>UserDetails.java` e `<Entity>UserDetailsService.java` da funcionalidade, e `security/appJwt.key` / `security/appJwt.pub`.

**Asserção nova**:

```text
o README contém "4 peças" e "3 peças" (ou "4 + 3") no contexto da autenticação
o README contém "config/authentication" e "config/properties"
o README contém "config/routes" e "CRUD"
o README NÃO contém "<Entity>/config/"
```

## 5. Ponto 4 — local dos testes

**Onde 4.1**: `Testabilidade → 2.1) SCHEMA TEST ENTIDADE-CONTRATO`.

**Atual** (linha 2139):

> o pacote `src/test/java/<entity_package>/contract/` só existe quando ...

**Alvo**:

> o pacote `src/test/java/<PACKAGE BASE>/<entity_package_name>/contract/` só existe quando `enable_folder_src_test_java=true` e `src/test/resources/contracts/contract.json` foi persistido. É o **único** local dos testes de contrato. Caso contrário, `snippet-20-contract_schema_test.groovy` remove o pacote.

**Onde 4.2**: `Flags → enable_folder_src_test_java` (linha 2890).

**Atual**:

> quando `false`, deleta `src/test/java/<Entity>/config/properties/` e `src/test/resources/properties/` inteiros.

**Alvo**:

> quando `false`, deleta `src/test/java/` e `src/test/resources/` inteiros. Com a árvore ligada, os testes de configuração ficam em `src/test/java/<PACKAGE BASE>/config/properties/` e os de contrato em `src/test/java/<PACKAGE BASE>/<entity_package_name>/contract/`.

**Asserção nova**:

```text
o README contém "src/test/java/<PACKAGE BASE>/<entity_package_name>/contract/"
o README contém "src/test/java/<PACKAGE BASE>/config/properties/"
o README NÃO contém "src/test/java/<entity_package_name>/contract/"
o README NÃO contém "src/test/java/<Entity>/config/properties/"
```

## 6. O que não muda

- Números publicados: 35 flags, 18 filesets, 29 arquivos de procedimento, 64 fragmentos, 26 fixtures.
- Seções de catálogo, Gates A–D, STOP-IN-05, cenários A–D, exemplos Pet Shop/Clínica.
- A frase de que o README é a fonte pública; a suíte `ReadmeConsistencyTest` continua derivando os números da árvore.
- O README do projeto gerado (`archetype-resources/README.md`) não publica esses caminhos e não precisa mudar.

## 7. Checklist

- [ ] Ponto 1: C2 inicial, C1 extração futura, sem "decisão posterior".
- [ ] Ponto 2: pacote base como prefixo do núcleo e da funcionalidade.
- [ ] Ponto 3: subseção núcleo/funcionalidade + efeito da opção de JWT.
- [ ] Ponto 4: local único do contrato + caminho dos testes de configuração.
- [ ] `ReadmeConsistencyTest` com as quatro asserções novas.
- [ ] 0 caminhos antigos no README.
- [ ] Nenhum número publicado alterado.
