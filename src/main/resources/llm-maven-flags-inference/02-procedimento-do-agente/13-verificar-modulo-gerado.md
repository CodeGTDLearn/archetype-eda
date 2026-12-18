**Sequência**: `02-procedimento-do-agente/12-executar-geracao-do-modulo-com-maven.md` → `02-procedimento-do-agente/13-verificar-modulo-gerado.md` → `02-procedimento-do-agente/14-tratar-falha-do-modulo.md`
**Entradas**: `modulo_gerado`; `contrato_materializado`; `coordenadas_modulo`; `modulo_resolvido`
**Entrega**: `modulo_verificado`
**Paradas**: `STOP-EXEC-01`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Verificar o módulo gerado

## 1. Depois de gerar

### 1.1 Validar o destino

Confirme que o módulo gerado está em:

```text
<destino>/<artifactId>
```

- A raiz do módulo precisa ter seu próprio `pom.xml`.
- Reporte o caminho absoluto do módulo gerado.
- Nenhum arquivo novo pode ter sido criado dentro da árvore do archetype.

### 1.2 Validar o `package`

Abra o arquivo da entidade:

```text
<Entity>.java
```

Leia a primeira linha:

```java
package ...;
```

Se o nome da entidade estiver duplicado, por exemplo:

```java
package org.clinica.cliente.cliente;
```

reexecute o archetype do zero com o `-Dpackage` corrigido.

Nunca edite o arquivo.

### 1.3 Validar o contrato copiado

Quando `enable_folder_src_test_java=true`, confirme:

```text
src/test/resources/contracts/<dominio>/contract.json
```

O arquivo deve ser byte a byte igual ao contrato materializado.

### 1.4 Compilar

Dentro do módulo gerado — em `<destino>/<artifactId>`, nunca na raiz do archetype:

```powershell
mvn clean compile
```

- `BUILD SUCCESS` = OK.
- Warning de `parent.relativePath` apontando para o projeto pai é benigno; reporte e siga.
- Reporte o caminho absoluto onde a compilação foi executada.

## 2. Verificação por tipo de módulo

- `domain-root`: `mvn clean compile` dentro do módulo gerado.
- `domain-child`: rode `mvn -q test-compile` no projeto pai. O contrato precisa existir em `src/test/resources/contracts/<dominio>/contract.json`.
- O pai não recebe `pom.xml` nem `ApiStarter.java` do filho.
- O `config/` do domínio viaja com o domínio.
- Se a compilação falhar, siga para `02-procedimento-do-agente/14-tratar-falha-do-modulo.md` e reporte o comando e a saída; não edite o código gerado.

## 3. Consumidores

- `02-procedimento-do-agente/14-tratar-falha-do-modulo.md` trata a falha da verificação.
- `02-procedimento-do-agente/15-classificar-entregaveis.md` classifica o módulo verificado.
- `02-procedimento-do-agente/16-emitir-relatorio-final.md` relata o resultado da compilação.
