**Sequência**: `02-procedimento-do-agente/06-verificar-sandbox.md` → `02-procedimento-do-agente/07-emitir-coordenadas-do-pacote-base.md` → `02-procedimento-do-agente/08-emitir-coordenadas-do-application-name.md`
**Entradas**: `pacote_base`; `pacote_da_entidade`
**Entrega**: `coordenadas_modulo`
**Paradas**: `STOP-IN-05`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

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
- O `pacote_base` vem de `01-inicializacao/03-resolver-pacote-base.md`; não derive de novo.
- Se a identidade não estiver resolvida, pare com `STOP-IN-05`.

## 2. Coordenadas do pacote

- `groupId` = `pacote_base`.
- `package` = `pacote_base`.
- `entity_package_name` segue `03-regras-de-formacao-do-contrato/03-resolver-pacote-da-entidade.md`: o valor explícito no contrato vence; sem valor explícito, deriva de `entity_name` em minúsculas, sem separadores.
- `entity_package_name` não leva separador: `PedidoItem` → `pedidoitem`.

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

- `02-procedimento-do-agente/08-emitir-coordenadas-do-application-name.md` acrescenta `artifactId` e `version` ao mesmo estado.
- `02-procedimento-do-agente/10-montar-comando-maven-com-flags-validadas.md` emite `-DgroupId` e `-Dpackage`.
