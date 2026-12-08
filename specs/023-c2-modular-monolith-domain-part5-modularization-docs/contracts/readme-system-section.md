# Contrato: Seção do Sistema no README

**Feature**: `023-c2-modular-monolith-domain-part5-modularization-docs`
**Arquivo**: `README.md`
**Âncora**: `sistema-de-modularizacao-c2`
**Título**: `## Sistema de Modularização C2 🧭`

## 1. Posição

- Inserir a seção entre o fim da seção `## Archetype Parcial` (linha 1597) e a âncora `<a id="acrescentando-novas-flags" name=`.
- Adicionar o item no índice depois do link `#archetype-parcial` e antes de `#acrescentando-novas-flags`.
- A seção usa a mesma convenção das demais: âncora `name`, título com link `↑ topo` e subseções numeradas.

## 2. Subseções obrigatórias

| # | Título | Tokens obrigatórios |
|---|---|---|
| 1 | Topologia e limites | `C2`, `C1`, `1 app`, `1 POM`, `1 jar`, `N pacotes`, `extração futura`, `sem migração`, `uma funcionalidade por execução`, `35 opções`, `18 filesets`, `9 opções`, `2 filesets` |
| 2 | As duas rotas | `shell`, `parcial`, `cria a aplicação`, `acrescenta uma funcionalidade`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `__eda_partial_sentinel__`, `raiz da aplicação` |
| 3 | Exemplo: Cliente → Produto | `clinica-dr-antonio`, `br.com.drantonio`, `Cliente`, `Produto`, `br.com.drantonio.cliente`, `br.com.drantonio.produto`, `src/test/resources/br/com/drantonio/cliente/contract/contract.json`, `src/test/resources/br/com/drantonio/produto/contract/contract.json` |
| 4 | Núcleo compartilhado e pacote por funcionalidade | `ApiStarter.java`, `config/authentication`, `config/properties`, `config/routes`, `<PACKAGE BASE>.<entity_package_name>`, `4 peças`, `3 vinculadas`, `não tem pasta config` |
| 5 | Contrato por funcionalidade | `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`, `src/test/java/<pacote base>/<entity_package_name>/contract/`, `não sobrescreve`, `1 contrato por funcionalidade` |
| 6 | Fonte única dos modelos e guarda | `src/main/resources/archetype-resources/`, `14 modelos`, `13`, `1 entidade transformada`, `0 cópias locais`, `generate-resources`, `target/generated-resources/`, `guarda` |
| 7 | Catálogo de opções e filesets | `35 opções`, `18 filesets`, `9 opções`, `2 filesets`, `nenhuma opção nova`, `não misturar` |
| 8 | Oráculo de paridade | `oráculo de paridade`, `20 arquivos`, `4 classes principais`, `15 arquivos de contrato`, `1 contrato JSON`, `pacote base`, `entity_package_name`, `entity_name`, `faltando na esquerda`, `faltando na direita`, `conteúdo difere`, `-Deda.verify.parity=true`, `opt-in`, `não é produção`, `não compara o app inteiro` |
| 9 | Limites e não-objetivos | `C1`, `migração`, `uma funcionalidade por execução`, `3 peças de autenticação`, `POM mínimo`, `múltiplas funcionalidades`, `byte a byte` |
| 10 | Testes e CI | `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.combined=true"`, `mvn -B test "-Deda.verify.parity=true"`, `mvn -B clean integration-test`, `mvn -B test "-Deda.verify.installed.jar=true"` |
| 11 | Para se aprofundar | Links para `#modularizacao-da-aplicacao`, `#archetype-parcial`, `#testabilidade`, `#flags-do-mvn-archetype-generate` e `#instalacao` |

## 3. Diagrama

A subseção 2 contém um bloco `text` com duas linhas:

```text
SHELL   ── cria o app + 1ª feature ──►  APP C2 (1 POM, 1 jar)
PARCIAL ── acrescenta a feature ─────►  APP C2 (mesma aplicação)
```

O diagrama deve caber em uma largura legível e não usar imagens.

## 4. Exemplo

A subseção 3 contém:

- Uma tabela com duas linhas: shell gera `Cliente`; parcial gera `Produto`.
- Os dois contratos nos caminhos `src/test/resources/br/com/drantonio/.../contract/contract.json`.
- Uma árvore final com `ApiStarter.java`, `config/`, `cliente/`, `produto/` e os dois contratos.
- A explicação de que um app, um POM e dois pacotes convivem no mesmo jar.

## 5. Seção de CI

A subseção `CI (GitHub Actions)` de `README.md:2258-2265` deve listar os seis passos na ordem:

```bash
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B -f feature-archetype/pom.xml clean install
mvn -B test "-Deda.combined=true"
mvn -B test "-Deda.verify.parity=true"
mvn -B clean integration-test
mvn -B test "-Deda.verify.installed.jar=true"
```

A seção deve explicar a ordem: shell instala e roda as suítes; parcial é instalado depois; cenário combinado e oráculo usam os dois artefatos; fixtures resolvem o shell do repositório local; o contrato do JAR lê o artefato instalado.

## 6. Proibições

A seção não pode conter:

- `Fase 3`.
- Contagens fixas de `pastas`, `suítes`, `checks` ou `fixtures`.
- `C1` como topologia atual.
- O oráculo como mecanismo de produção.
- Comparação byte a byte do app inteiro.
- Migração de projetos já gerados.
- Compartilhamento das 3 peças de autenticação do shell.
- Unificação do POM mínimo com o POM do shell.
- O caminho antigo `src/test/resources/contracts/contract.json`.
- Promessa de opção nova.

## 7. Aceite

- A âncora e o título existem.
- O índice aponta para a seção.
- As 11 subseções existem com os tokens mínimos.
- O diagrama e o exemplo existem.
- A seção de CI lista os seis passos na ordem.
- Nenhuma proibição é violada.
- `mvn -B test` passa com 54/54 suítes.
