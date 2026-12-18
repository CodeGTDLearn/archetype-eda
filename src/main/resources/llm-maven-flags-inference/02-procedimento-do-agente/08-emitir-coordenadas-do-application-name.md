**Sequência**: `02-procedimento-do-agente/07-emitir-coordenadas-do-pacote-base.md` → `02-procedimento-do-agente/08-emitir-coordenadas-do-application-name.md` → `02-procedimento-do-agente/09-emitir-destino-da-geracao.md`
**Entradas**: `coordenadas_modulo`; `application_name`; `entity_name`
**Entrega**: `coordenadas_modulo`
**Paradas**: `STOP-IN-05`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Emitir as coordenadas nativas do application name

## 1. Regra do `artifactId`

- `artifactId` = application name.
- O `application_name` vem de `01-inicializacao/02-resolver-application-name.md`; não derive de novo.
- `artifactId` nunca usa o nome da entidade em kebab-case: `PedidoItem` não vira `pedido-item`.
- `entity_package_name` não leva separador: `PedidoItem` → `pedidoitem`.
- `version` = `1.0.0-SNAPSHOT`.
- A SPEC não informa `groupId`, `artifactId` nem `version`.

## 2. Exemplos

Application name `petshop-feliz`:

- `artifactId=petshop-feliz`.
- `entity_name=Veterinario`, `entity_package_name=veterinario`.
- Pacote `br.com.petshopfeliz.veterinario`.

Application name `clinica-dr-antonio`:

- `artifactId=clinica-dr-antonio`.
- `entity_name=Medico`, `entity_package_name=medico`.
- Pacote `br.com.drantonio.medico`.

## 3. Confirmações da identidade

Antes de montar a command line, confirme e exiba:

- application name;
- package base resolvido;
- `groupId`;
- `artifactId`;
- `package`;
- pacote completo da entidade;
- nome do jar (`<artifactId>-<version>.jar`).

## 4. Consumidores

- `02-procedimento-do-agente/10-montar-comando-maven-com-flags-validadas.md` emite `-DartifactId` e `-Dversion`.
