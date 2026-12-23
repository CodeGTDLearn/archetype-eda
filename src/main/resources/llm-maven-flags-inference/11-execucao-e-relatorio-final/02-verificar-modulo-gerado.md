**Sequência**: `11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md` → `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md` → `11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md`
**Entradas**: `modulo_gerado`; `contrato_materializado`; `coordenadas_modulo`; `modulo_resolvido`
**Entrega**: `modulo_verificado`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Verificar o módulo gerado

## 1. Depois de gerar

### 1.1 Validar o destino

A verificação do destino é obrigatória. O caminho absoluto do módulo gerado e a confirmação do `pom.xml` são exibidos somente quando o switch `relatorio_verificacao_pos_geracao_caminho_absoluto_e_pom_do_modulo` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

Confirme que o módulo gerado está em:

```text
<destino>/<artifactId>
```

- A raiz do módulo precisa ter seu próprio `pom.xml`.
- Com o switch ligado, reporte o caminho absoluto do módulo gerado e a confirmação do `pom.xml`.
- Nenhum arquivo novo pode ter sido criado dentro da árvore do archetype.

### 1.2 Validar o `package`

A validação do `package` é obrigatória. O resultado é exibido somente quando o switch `relatorio_verificacao_pos_geracao_package_da_entidade_gerada` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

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

siga para `11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md`; não edite o arquivo.

Com o switch ligado, reporte o resultado da validação do `package`.

### 1.3 Validar o contrato copiado

A verificação do contrato copiado é obrigatória e executa mesmo com o switch desligado. O resultado é exibido somente quando o switch `relatorio_verificacao_pos_geracao_copia_byte_a_byte_do_contrato` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

Quando `enable_folder_src_test_java=true`, confirme:

```text
src/test/resources/contracts/<dominio>/contract.json
```

O arquivo deve ser byte a byte igual ao contrato materializado. Com o switch ligado, reporte o resultado da cópia byte a byte ou o aviso de origem ausente.

### 1.4 Compilar

A compilação é obrigatória e executa mesmo com o switch desligado. O resultado do `mvn clean compile` é exibido somente quando o switch `relatorio_verificacao_pos_geracao_resultado_da_compilacao_maven` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

Dentro do módulo gerado — em `<destino>/<artifactId>`, nunca na raiz do archetype:

```powershell
mvn clean compile
```

- `BUILD SUCCESS` = OK.
- Warning de `parent.relativePath` apontando para o projeto pai é benigno; com o switch ligado, reporte e siga.
- Com o switch ligado, reporte o caminho absoluto onde a compilação foi executada.
- Em falha, o comando, a saída relevante e o diagnóstico de `11/03` são sempre exibidos, independentemente do switch.

## 2. Verificação por tipo de módulo

As verificações abaixo são obrigatórias com qualquer switch. O resultado do domínio-filho é exibido somente quando o switch `relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

- `domain-root`: `mvn clean compile` dentro do módulo gerado; o bloco de verificação do domínio-filho fica vazio.
- `domain-child`: rode `mvn -q test-compile` no projeto pai. O contrato precisa existir em `src/test/resources/contracts/<dominio>/contract.json`.
- Com o switch `relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai` ligado, exiba o comando `mvn -q test-compile` no pai, o contrato namespaced e a confirmação de que o pai não recebeu `pom.xml` nem `ApiStarter.java` do filho.
- O pai não recebe `pom.xml` nem `ApiStarter.java` do filho.
- O `config/` do domínio viaja com o domínio.
- Se a compilação falhar, siga para `11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md` e reporte o comando e a saída; não edite o código gerado.

## 3. Consumidores

- `11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md` trata a falha da verificação.
- `11-execucao-e-relatorio-final/04-classificar-entregaveis.md` classifica o módulo verificado.
- `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` relata o resultado da compilação.
