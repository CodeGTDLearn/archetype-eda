**Sequência**: `02-procedimento-do-agente/06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` → `02-procedimento-do-agente/07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` → `02-procedimento-do-agente/08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md`
**Entradas**: `modulo_gerado`; `contrato_materializado`; `coordenadas_modulo`; `modulo_resolvido`
**Entrega**: `modulo_verificado`
**Paradas**: `STOP-EXEC-01`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Verificar o diretório gerado, o pacote, a cópia do contrato e o build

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

## 2. Em caso de falha

- Não edite o código gerado.
- Reporte o comando executado.
- Reporte a saída relevante.
- Corrija a flag de entrada e reexecute do zero.
- Se a falha vier do catálogo ou do pós-processador, pare com STOP-EXEC-01 e reporte o JAR como incompleto.

## 3. Se o resultado estiver errado

- Reexecute o archetype do zero.
- Corrija a flag de entrada, não o arquivo gerado.
- Reporte o comando antigo e o novo.

## 4. Verificacao por tipo de modulo

- `domain-root`: `mvn clean compile` dentro do modulo gerado.
- `domain-child`: rode `mvn -q test-compile` no projeto pai. O contrato precisa existir em `src/test/resources/contracts/<dominio>/contract.json`.
- O pai nao recebe `pom.xml` nem `ApiStarter.java` do filho.
- O `config/` do dominio viaja com o dominio.
- Se a compilacao falhar, reporte o comando e a saida; nao edite o codigo gerado.
