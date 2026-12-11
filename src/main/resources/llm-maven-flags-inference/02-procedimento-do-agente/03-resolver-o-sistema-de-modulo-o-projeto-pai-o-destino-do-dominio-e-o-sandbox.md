**Sequência**: `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md` → `02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md` → `02-procedimento-do-agente/04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`
**Entradas**: `spec_validada`; `destino_validado`
**Entrega**: `modulo_resolvido`
**Paradas**: `STOP-IN-04`, `STOP-RULE-01`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Resolver o sistema de módulo, o projeto pai, o destino do domínio e o sandbox

## 1. Papel deste prompt

Este é o dono único da resolução de modulação. Nenhum outro prompt decide o tipo de módulo, o projeto pai, a pasta do domínio no pai ou o sandbox.

A saída é o estado `modulo_resolvido`:

```text
modulo_resolvido:
  tipo: domain-root | domain-child
  projeto_pai: <caminho absoluto | vazio>
  target_domain_dir: <caminho absoluto>
  sandbox: <caminho absoluto | vazio>
  output_directory: <caminho absoluto>
  verificacao: <comando de verificação do módulo>
```

## 2. Ler o tipo de módulo

O spec declara o tipo em `RAIZ` ou `SECUNDARIO`. Converta:

| Spec | `moduleType` | `tipo` |
|---|---|---|
| `RAIZ` | `domain-root` | `domain-root` |
| `SECUNDARIO` | `domain-child` | `domain-child` |

- Tipo ausente ou fora da tabela: pare com `STOP-RULE-01` e mostre os dois valores aceitos.
- Nunca derive o tipo do contrato, do package ou do destino.

## 3. Resolver `domain-root`

- `output_directory` = `destino_validado`.
- `projeto_pai` = vazio; `sandbox` = vazio.
- `target_domain_dir` = `output_directory`.
- `verificacao` = `mvn -f "<output_directory>/pom.xml" test`.

## 4. Resolver `domain-child`

### 4.1 Projeto pai

1. `output_directory` = `destino_validado`.
2. Suba a partir de `output_directory` até encontrar um `pom.xml`.
3. Leia o `pom.xml` e confirme o marcador `<edaModuleType>domain-root</edaModuleType>`.
4. Sem `pom.xml` acima, ou sem o marcador, pare com `STOP-IN-04` e reporte o caminho percorrido.

Nunca presuma o pai: não use o diretório corrente, a raiz do repositório nem o caminho do archetype.

### 4.2 Destino do domínio no pai

- Leia `groupId` do `pom.xml` do pai.
- `target_domain_dir` = `<projeto_pai>/src/main/java/<groupId em pastas>/<domínio>`.
- O `<domínio>` é a pasta de domínio informada no spec (nome da entidade em kebab-case).

### 4.3 Sandbox

- `sandbox` = pasta temporária `archetype-sandbox-*` criada pelo pós-processador em `java.io.tmpdir`.
- O agente registra o caminho; quem cria e remove é o pós-processador.
- O sandbox nunca é o destino final e nunca fica dentro do pai.

### 4.4 Verificação

- `verificacao` = `mvn -f "<projeto_pai>/pom.xml" test`.

## 5. Invariantes

- `target_domain_dir` e `output_directory` nunca são o mesmo caminho.
- Nenhum caminho resolvido pode ficar dentro da árvore do archetype; nesse caso, pare com `STOP-IN-04`.
- O prompt não repete a linha de comando, o modelo aninhado, a materialização do contrato nem a lista de caminhos do sobre o mapa.
- `moduleType` não muda: este prompt apenas lê e traduz o tipo declarado.

## 6. Entrega

Publique `modulo_resolvido` para os prompts seguintes:

- `04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` consome `output_directory` e mantém apenas a mecânica de `outputDirectory`.
- `05`, `06`, `07` e `08` consomem `modulo_resolvido` sem repetir a regra de pai, destino e sandbox.