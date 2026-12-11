# Contrato: Entrega do Domínio-Filho

## Propósito

Este contrato define o que o `domain-child` valida, copia, protege, relata e recusa. Ele é a fonte para `DomainChildFlowTest`, `DomainChildContractTest` e para o relatório final.

## 1. Projeto pai

| Requisito | Regra | Falha |
|---|---|---|
| Descoberta | subir do destino e usar o primeiro `pom.xml` | `MOD-01` se não houver pom |
| Tipo | o primeiro pom precisa ter `edaModuleType=domain-root` | `MOD-02` se não for |
| Coordenadas | `groupId`, `artifactId` e `version` presentes | `MOD-02` |
| Testes | `spring-boot-starter-test` e H2 presentes | `MOD-12` |
| Pasta de testes | `enable_folder_src_test_java=true` | `MOD-12` |
| Destino | diretório do domínio precisa existir | `MOD-03` |

Regra de parada: se o primeiro `pom.xml` não for `domain-root`, a busca não continua subindo.

## 2. Sandbox

| Requisito | Regra | Falha |
|---|---|---|
| Origem | `outputDirectory` do Maven | — |
| Prefixo | nome começa com `archetype-sandbox-` | `MOD-05` |
| Pai | pai do sandbox dentro de `java.io.tmpdir` | `MOD-05` |
| Caminho | canônico, diferente de raiz de disco, home e raiz do pai | `MOD-05` |
| Árvore | domínio, `src/test/java`, `src/test/resources` e contrato | `MOD-12` |
| Limpeza | remover só quando o caminho é seguro | `MOD-09` em falha |

## 3. Cópia seletiva

Os generators novos definem funções; a execução acontece dentro do handler do filho, depois da validação, do lock e do journal.

Inclusões:

1. árvore do domínio em `src/main/java/<entity_package_name>/**`;
2. árvore `src/test/java/**`;
3. árvore `src/test/resources/**` (exceto os recursos de identidade do filho e `contracts/**`);
4. contrato em `src/test/resources/contracts/<domínio>/contract.json`.

Exclusões:

- `pom.xml`;
- `ApiStarter.java`;
- `config/**`.
- Recursos de identidade do filho no root de `src/test/resources` (`application*.properties`, `application*.yml`, `banner.txt`, `logback*.xml`): eles carregam o `artifactId` do filho e sobrescreveriam a identidade do pai.

Regras:

- O conteúdo é preservado byte a byte.
- Um hash SHA-256 é conferido entre origem e destino.
- Caminhos repetidos entre as inclusões são copiados uma vez.
- Diretórios de topo existentes abortam com `MOD-04`.
- Arquivos alvo existentes abortam com `MOD-06` e listam os arquivos.
- Qualquer falha de cópia ou ajuste dispara rollback.

## 4. Pacote e contrato

| Item | Regra |
|---|---|
| `<domínio>` | `entity_package_name` |
| Pacote do filho | `<groupId do pai>.<domínio>` |
| `package`/`import` dos `.java` | reescritos para o pacote do pai |
| Caminho do contrato | `src/test/resources/contracts/<domínio>/contract.json` |
| Contrato antigo | removido depois da reescrita |
| Campo `package` do contrato | reescrito para o pacote do pai |
| `ContractJson.CONTRACT_RESOURCE` | `/contracts/<domínio>/contract.json` |
| Valores de negócio | inalterados |

## 5. Lock e journal

| Item | Regra |
|---|---|
| Lock | `<parentRoot>/.archetype-domain-child.lock` |
| Journal | `<parentRoot>/.archetype-domain-child.journal` |
| Dono | só a execução que criou o lock o remove |
| Journal órfão | aborta com `MOD-08` |
| Lock alheio | aborta com `MOD-08` (ou `MOD-07` quando o lock está ativo) |
| Conteúdo | alvo, ação, hash e resultado |

## 6. Relatório final

O relatório precisa conter:

- alvos copiados;
- número de arquivos;
- caminho do contrato;
- caminho do sandbox;
- lock removido;
- journal removido;
- passos manuais.

Passos manuais:

- ajustar a classe de inicialização do root, se necessário;
- ajustar o pom do pai, se necessário;
- conectar rotas e beans manualmente;
- criar ou ajustar o schema do banco;
- rodar `mvn test` no pai;
- regenerar raízes antigas sem o marcador.

## 7. Códigos de parada

| Código | Gatilho |
|---|---|
| `MOD-01` | destino sem `pom.xml` acima |
| `MOD-02` | primeiro pom não é `domain-root` ou coordenadas ausentes |
| `MOD-03` | diretório do domínio ausente |
| `MOD-04` | diretórios de topo já existem |
| `MOD-05` | sandbox inválido |
| `MOD-06` | arquivos alvo já existem |
| `MOD-07` | lock ativo de outra execução |
| `MOD-08` | journal órfão ou lock alheio |
| `MOD-09` | falha de limpeza do sandbox |
| `MOD-10` | tipo reservado |
| `MOD-11` | tipo desconhecido |
| `MOD-12` | flag de testes desligada, dependências ausentes ou árvore obrigatória incompleta |

## 8. Invariantes

- O pai fica inalterado em todo aborto.
- O sandbox válido é removido mesmo em aborto; o inválido não é tocado.
- O lock de outra execução é preservado.
- Nenhum arquivo de configuração do filho aparece no pai.
- As duas árvores de teste e o contrato existem após o caminho feliz.
- As 21 classes de teste aparecem nas duas árvores.

## 9. Testes

- `DomainChildFlowTest`: caminho feliz e oito códigos ativos.
- `DomainChildContractTest`: pacote, contrato, 21 classes e falha injetada.
- `CoverageRegistryTest`: oito códigos ativos e fragmentos.
- `ReadmeConsistencyTest`: contagens 72 e 74.