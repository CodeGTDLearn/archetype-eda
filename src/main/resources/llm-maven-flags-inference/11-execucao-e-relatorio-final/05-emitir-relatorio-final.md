**Sequência**: `11-execucao-e-relatorio-final/04-classificar-entregaveis.md` → `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` → `fim`
**Entradas**: `classificacao_do_modulo`; `modulo_verificado`; `proveniencia`; `comando_maven`; `destino_validado`; `modulo_resolvido`
**Entrega**: `relatorio_final`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Emitir o relatório final do procedimento

## 1. Relatório de tokens

Tabela:

| Etapa | Tokens de entrada | Tokens de saída | Total |
|---|---:|---:|---:|
| Leitura do JAR | | | |
| Derivação | | | |
| Execução | | | |
| Verificação | | | |
| **Total geral** | | | |

Se não for possível medir com precisão, marque como **estimativa**.

## 2. Economia

- Liste os arquivos gerados.
- Estime os tokens que o modelo gastaria escrevendo esse boilerplate à mão.
- Mostre a economia em valor absoluto.
- Mostre a economia em percentual.

## 3. Resumo final

Inclua:

- status dos Gates A, B, C e D da premissa de entrada;
- destino de geração: caminho absoluto do módulo gerado;
- command line executada;
- resultado da validação do `package`;
- resultado da cópia do contrato;
- resultado do `mvn clean compile`;
- classificação do módulo;
- proveniência resumida;
- avisos e pendências.

## 4. Saídas obrigatórias

- Tabela de proveniência por flag.
- Command line executada.
- Execução do comando.
- Validação do `package` do arquivo gerado.
- Verificação do contrato copiado, quando aplicável.
- Compilação do módulo gerado.
- Relatório final com classificação, tokens e economia.

## 5. Relatório do domínio-filho

Quando o tipo for `domain-child`, o relatório final inclui:

- alvos copiados: domínio, `src/test/java`, `src/test/resources` e contrato;
- número de arquivos copiados;
- caminho do contrato namespaced: `contracts/<dominio>/contract.json`;
- caminho do sandbox removido;
- lock e journal removidos pelo dono;
- passos manuais: classe de inicialização do root, pom do pai, rotas e beans, schema do banco, `mvn test` no pai e regeneração de raízes antigas sem o marcador.
