**Sequência**: `08-decisao-e-materializacao-do-contrato/04-emitir-caminho-do-contrato.md` → `09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md` → `09-montagem-do-comando-maven/02-verificar-checklist-do-comando-maven.md`
**Entradas**: `flags_validadas`; `opcoes_de_flags`; `coordenadas_modulo`; `contrato_materializado`; `destino_validado`; `modulo_resolvido`
**Entrega**: `template_do_comando`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Montar o template da linha de comando do Maven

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
  '-D<flag-opcional>=<valor-final>' `
  '-DoutputDirectory=<destino-absoluto>'
```

A propriedade `outputDirectory` é nativa do plugin de geração de archetype e não é flag do catálogo. Ela precisa estar presente em toda geração. O módulo nasce em `<destino>/<artifactId>`.

Cada valor tem um dono único:

- `moduleType` vem de `05/01`;
- `groupId` e `package` vêm de `06/01`;
- `artifactId` e `version` vêm de `06/02`;
- `outputDirectory` vem de `06/03`;
- as flags opcionais vêm de `opcoes_de_flags` (`02/06`), já com o valor final de `08/01`.

Cada flag de `opcoes_de_flags` entra como um `-D` próprio. Flag ausente do conjunto não é
emitida: o default do catálogo se aplica sem `-D`.

## 2. Regras de PowerShell

- Coloque todos os `-D...` entre aspas simples.
- Não use parênteses nos valores.
- Não quebre a linha com `\`; use uma linha única ou a continuação do PowerShell.
- O caminho do destino também vai entre aspas — inclusive quando contiver espaços, acentos ou barras invertidas.

## 3. Consumidores

- `09-montagem-do-comando-maven/02-verificar-checklist-do-comando-maven.md` confere o template item por item e entrega o `comando_maven`.
- `11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md` executa o `comando_maven`.
