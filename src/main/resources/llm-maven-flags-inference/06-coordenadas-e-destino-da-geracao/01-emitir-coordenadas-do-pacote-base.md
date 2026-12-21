**Sequência**: `05-gerenciamento-de-modulos/04-verificar-sandbox.md` → `06-coordenadas-e-destino-da-geracao/01-emitir-coordenadas-do-pacote-base.md` → `06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md`
**Entradas**: `pacote_base`; `pacote_da_entidade`
**Entrega**: `coordenadas_modulo`
**Paradas**: `STOP-IN-05`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Emitir as coordenadas nativas do pacote base

## 1. Regra do `package`

O archetype declara:

```text
package ${package}.${entity_package_name}
```

Portanto:

- `-Dpackage` é o **pacote-base**.
- O archetype concatena `entity_package_name` automaticamente.
- Nunca inclua o nome da entidade em `-Dpackage`.
- O `pacote_base` vem de `02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md`; não derive de novo.
- Se a identidade não estiver resolvida, pare com `STOP-IN-05`.

## 2. Coordenadas do pacote

- `groupId` = `pacote_base`.
- `package` = `pacote_base`.
- `entity_package_name` vem de `04-classificacao-e-identidade-do-contrato/03-resolver-pacote-da-entidade.md`; não derive aqui.

## 3. Coerência do pacote

- Se o package base terminar com `.` + `entity_package_name`, pare com `STOP-IN-05`.
- Exemplo proibido: package base `br.com.drantonio.medico` com `entity_package_name=medico`.
- O resultado correto é `br.com.drantonio`.

## 4. Exemplos

Application name `petshop-feliz`, package base `br.com.petshopfeliz`, entidade `Veterinario`:

```text
-Dpackage=br.com.petshopfeliz
```

Resultado:

```java
package br.com.petshopfeliz.veterinario;
```

Errado:

```text
-Dpackage=br.com.petshopfeliz.veterinario
```

Resultado:

```java
package br.com.petshopfeliz.veterinario.veterinario;
```

## 5. Consumidores

- `06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md` acrescenta `artifactId` e `version` ao mesmo estado.
- `09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md` emite `-DgroupId` e `-Dpackage`.
