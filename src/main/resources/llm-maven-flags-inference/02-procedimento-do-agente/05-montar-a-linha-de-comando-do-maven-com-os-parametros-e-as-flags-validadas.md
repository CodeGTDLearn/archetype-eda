**Sequência**: `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` → `02-procedimento-do-agente/05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` → `03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md`
**Entradas**: `flags_validadas`; `coordenadas_modulo`; `contrato_materializado`; `destino_validado`; `modulo_resolvido`
**Entrega**: `comando_maven`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Montar a linha de comando do Maven com os parâmetros e as flags validadas

## 1. Template

```powershell
mvn org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate --batch-mode `
  '-DarchetypeGroupId=com.eda-archetype' `
  '-DarchetypeArtifactId=eda-archetype' `
  '-DarchetypeVersion=<versão>' `
  '-DgroupId=<package-base>' `
  '-DartifactId=<application-name>' `
  '-Dversion=1.0.0-SNAPSHOT' `
  '-Dpackage=<package-base>' `
  '-Dentity_name=<Entidade>' `
  '-Dentity_package_name=<pacote-da-entidade>' `
  '-DmoduleType=<domain-root|domain-child>' `
  '-DoutputDirectory=<destino-absoluto>'
```

A propriedade `outputDirectory` é nativa do plugin de geração de archetype e não é flag do catálogo. Ela precisa estar presente em toda geração. O módulo nasce em `<destino>/<artifactId>`.

O valor de `moduleType` vem de `02/03` §6. No `domain-child`, o destino aponta para o sandbox `archetype-sandbox-*` e o comando roda a partir da raiz do pai; o filho é verificado no pai com `mvn -q test-compile`.

`groupId`, `artifactId` e `version` seguem a identidade de `02/03` §2: `groupId` e `package` = package base resolvido, `artifactId` = application name, `version` = `1.0.0-SNAPSHOT`.

## 2. Regras de PowerShell

- Coloque todos os `-D...` entre aspas simples.
- Não use parênteses nos valores.
- Não quebre a linha com `\`; use uma linha única ou a continuação do PowerShell.
- O caminho do destino também vai entre aspas — inclusive quando contiver espaços, acentos ou barras invertidas.

## 3. Checklist antes de executar

Antes de executar, confira:

- [ ] `package` não contém o nome da entidade.
- [ ] `entity_name` está em PascalCase.
- [ ] `entity_package_name` está em minúsculas.
- [ ] `artifactId` é o application name.
- [ ] application name não é o entity_name em kebab-case.
- [ ] package base não termina com o entity_package_name.
- [ ] `entity_contract_file_path` usa barras normais.
- [ ] `enable_custom_entity_attributes` está coerente com os atributos.
- [ ] `outputDirectory` está presente, é absoluto e usa barras normais.
