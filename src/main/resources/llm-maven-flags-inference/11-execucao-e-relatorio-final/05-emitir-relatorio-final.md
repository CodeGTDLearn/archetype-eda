**Sequência**: `11-execucao-e-relatorio-final/04-classificar-entregaveis.md` → `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` → `fim`
**Entradas**: `classificacao_do_modulo`; `modulo_verificado`; `proveniencia`; `comando_maven`; `destino_validado`; `modulo_resolvido`
**Entrega**: `relatorio_final`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Emitir o relatório final do procedimento

## 1. Relatório de tokens

O relatório de tokens é exibido somente quando o switch `relatorio_resultado_da_geracao_consumo_de_tokens_por_fase` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

Quando o switch estiver ligado, exiba a tabela:

| Etapa | Tokens de entrada | Tokens de saída | Total |
|---|---:|---:|---:|
| Leitura do JAR | | | |
| Derivação | | | |
| Execução | | | |
| Verificação | | | |
| **Total geral** | | | |

Se não for possível medir com precisão, marque como **estimativa**.

## 2. Economia

A economia é exibida somente quando o switch `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

Quando o switch estiver ligado:

- Liste os arquivos gerados.
- Estime os tokens que o modelo gastaria escrevendo esse boilerplate à mão.
- Mostre a economia em valor absoluto.
- Mostre a economia em percentual.

## 3. Resumo final

O resumo final é exibido somente quando o switch `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

Quando o switch estiver ligado, inclua:

- status dos Gates A, B, C e D da premissa de entrada;
- citação do use-case;
- destino de geração: caminho absoluto do módulo gerado;
- command line executada;
- resultado da validação do `package`;
- resultado da cópia do contrato;
- resultado do `mvn clean compile`;
- classificação do módulo;
- proveniência resumida;
- descartadas resumidas;
- avisos e pendências.

## 4. Saídas obrigatórias

As saídas obrigatórias são executadas e exibidas conforme os switches; esta lista é conferência interna do agente e não gera bloco próprio.

- Tabela de proveniência por flag.
- Command line executada.
- Execução do comando.
- Validação do `package` do arquivo gerado.
- Verificação do contrato copiado, quando aplicável.
- Compilação do módulo gerado.
- Relatório final com classificação, tokens e economia.

## 5. Relatório do domínio-filho

O relatório do domínio-filho é exibido somente quando o switch `relatorio_resultado_da_geracao_detalhes_do_dominio_filho` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

Quando o tipo for `domain-child` e o switch estiver ligado, inclua:

- alvos copiados: domínio, `src/test/java`, `src/test/resources` e contrato;
- número de arquivos copiados;
- caminho do contrato namespaced: `contracts/<dominio>/contract.json`;
- caminho do sandbox removido;
- lock e journal removidos pelo dono;
- passos manuais: classe de inicialização do root, pom do pai, rotas e beans, schema do banco, `mvn test` no pai e regeneração de raízes antigas sem o marcador.

No `domain-root`, o bloco do domínio-filho fica vazio.

## 6. Bloco destacado de confirmação mínima

Em ciclo concluído com sucesso, quando o switch `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` estiver desligado, exiba o bloco destacado de confirmação mínima:

```text
---
> ## ✅ MÓDULO GERADO COM SUCESSO
>
> - **Entidade:** <entity_name>
> - **Pacote:** <pacote completo da entidade>
> - **Aplicação:** <application name>
> - **Destino:** <destino_validado>
> - **Módulo gerado em:** <destino_validado>/<application name>
> - **Compilação:** concluída com BUILD SUCCESS usando JDK <jdk_usado> (<distribuicao_jdk>), pois o Maven padrão usa JDK <jdk_padrao_maven> e o projeto foi gerado com Java <java_version>.
> - **IntelliJ IDEA:** projeto <application name> aberto.
---
```

- O campo `Destino` é o `destino_validado` da marcação `PASTA DE DESTINO`, inclusive no `domain-child`.
- O campo `Módulo gerado em` é o caminho absoluto do módulo gerado, sempre `<destino_validado>/<application name>` (equivalente a `<destino>/<artifactId>` de `06/03` e `11/02`).
- O campo `Compilação` reporta o resultado real do `mvn clean compile` (`BUILD SUCCESS`), o JDK usado (`<jdk_usado>` e `<distribuicao_jdk>`), o JDK padrão do Maven (`<jdk_padrao_maven>`) e o `java_version` do projeto; preencha com os valores reais do ambiente e da execução, nunca com valores fixos.
- O campo `IntelliJ IDEA` confirma a abertura do projeto gerado no IntelliJ IDEA apenas quando o comando de abertura for executado com sucesso; se não for possível abrir, informe o motivo em vez de afirmar a abertura.
- Quando o switch `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` estiver ligado, o resumo final já confirma o resultado e o bloco não é repetido.
- Em falha, o bloco não aparece; as mensagens de erro ou parada continuam sendo exibidas normalmente.
