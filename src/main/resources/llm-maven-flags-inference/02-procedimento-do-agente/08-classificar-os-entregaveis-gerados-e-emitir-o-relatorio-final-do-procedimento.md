**Sequência**: `02-procedimento-do-agente/07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` → `02-procedimento-do-agente/08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md` → `fim`
**Entradas**: `modulo_verificado`; `proveniencia`; `comando_maven`; `destino_validado`; `modulo_resolvido`
**Entrega**: `relatorio_final`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Classificar os entregáveis gerados e emitir o relatório final do procedimento

## 1. Classificação do módulo

Informe se o módulo é **central** ou **secundário**.

A classificação é inferida; o JAR não define esses termos.

### Central

- Concentra a entidade principal do domínio.
- Outros módulos dependem dele.
- Expõe ou publica eventos que outros consomem.

### Secundário

- Apoia o domínio.
- Depende de outros módulos.
- Não é referência para eles.

Justifique em 2 ou 3 linhas, com base no use-case.

## 2. Relatório de tokens

Tabela:

| Etapa | Tokens de entrada | Tokens de saída | Total |
|---|---:|---:|---:|
| Leitura do JAR | | | |
| Derivação | | | |
| Execução | | | |
| Verificação | | | |
| **Total geral** | | | |

Se não for possível medir com precisão, marque como **estimativa**.

## 3. Economia

- Liste os arquivos gerados.
- Estime os tokens que o modelo gastaria escrevendo esse boilerplate à mão.
- Mostre a economia em valor absoluto.
- Mostre a economia em percentual.

## 4. Resumo final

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

## 5. Saídas obrigatórias

- Tabela de proveniência por flag.
- Command line executada.
- Execução do comando.
- Validação do `package` do arquivo gerado.
- Verificação do contrato copiado, quando aplicável.
- Compilação do módulo gerado.
- Relatório final com classificação, tokens e economia.

## 6. Relatorio do dominio-filho

Quando o tipo for `domain-child`, o relatorio final inclui:

- alvos copiados: dominio, `src/test/java`, `src/test/resources` e contrato;
- numero de arquivos copiados;
- caminho do contrato namespaced: `contracts/<dominio>/contract.json`;
- caminho do sandbox removido;
- lock e journal removidos pelo dono;
- passos manuais: classe de inicializacao do root, pom do pai, rotas e beans, schema do banco, `mvn test` no pai e regeneracao de raizes antigas sem o marcador.
