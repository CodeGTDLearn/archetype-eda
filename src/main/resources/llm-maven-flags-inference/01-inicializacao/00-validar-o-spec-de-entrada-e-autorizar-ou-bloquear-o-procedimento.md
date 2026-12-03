**Sequência**: `início` → `01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md` → `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`
**Entradas**: `spec`
**Entrega**: `spec_validada`; `contrato_validado`; `destino_validado`
**Paradas**: `STOP-IN-01`, `STOP-IN-02`, `STOP-IN-03`, `STOP-IN-04`, `STOP-IN-05`
**Referências normativas**: `05-referencias-normativas-do-procedimento/01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md`; `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Validar o spec de entrada e autorizar ou bloquear o procedimento

Este é o ponto de entrada do **Procedimento para Especificação** do archetype EDA.

Você está lendo um arquivo que viaja dentro do JAR do archetype:

```text
com.eda-archetype:eda-archetype
```

A partir daqui, o JAR é a fonte da verdade do procedimento. O spec que você recebeu contém apenas as entradas personalizáveis.

## 0. Premissa de entrada — irretratável

Toda inferência começa por exatamente um spec com duas partes, nesta ordem:

1. use-case: texto;
2. contrato: objeto JSON.

O contrato vem sempre depois do use-case.

### 0.1 Marcadores

Identifique as partes pelos marcadores:

- use-case: `USE-CASE` ou `USE CASE`;
- contrato: `CONTRATO` ou `CONTRATO JSON`.

Sem marcador reconhecível, a parte é tratada como ausente.

### 0.2 Gates

Avalie sempre nesta ordem: Gate A, Gate B, Gate C, Gate D.

**Gate A — use-case ausente**

Pare com STOP-IN-01 quando o use-case não existir, estiver em branco ou não tiver marcador.

- Não leia nem avalie o contrato.
- Não derive entidade, atributos ou flags.

**Gate B — contrato ausente**

Pare com STOP-IN-02 quando o use-case existir e o contrato:

- não existir;
- estiver em branco;
- for `{}`;
- não for um objeto JSON.

Não infira o nome pelo use-case.

Não use default (`MyEntity`).

Não emita `entity_contract_file_path=none`.

**Gate C — ordem violada**

Pare com STOP-IN-03 quando o contrato aparecer antes do use-case no spec.

A posição do contrato precisa ser maior que a posição da última ocorrência do marcador de use-case.

**Gate D — destino de geração ausente, inválido ou proibido**

Avalie depois dos Gates A, B e C.

Pare com STOP-IN-04 e pergunte — sem derivar e sem executar — quando a pasta de destino:

- não estiver declarada no spec (marcação `PASTA DE DESTINO` ausente);
- for caminho relativo, contiver `~` ou sinalização de fim de arquivo;
- estiver dentro da árvore do archetype.

O destino dentro da árvore do archetype é proibido de forma **absoluta**: não existe confirmação do operador que o autorize. Ao recusar, avise e pergunte onde fica o destino. Se o operador insistir que o destino é a própria pasta do archetype, finalize com STOP-IN-04. Se continuar sem informar um destino, faça o mesmo.

Nunca presuma destino. Não use o diretório de trabalho corrente, a raiz do archetype, `src/`, `target/` ou pasta do próprio archetype. Uma sugestão de pasta temporária, fora da árvore do archetype, só pode ser aplicada após confirmação explícita do operador.

### 0.3 Contrato de Parada Dura

Toda parada dura usa este contrato. A mensagem tem 10 campos e é escrita em português.

| # | Campo | Regra |
|---:|---|---|
| 1 | Código | `STOP-<CATEGORIA>-<NN>`, único, no título |
| 2 | O que aconteceu | Fato objetivo, em uma frase curta |
| 3 | Onde está | Nome legível da seção e caminho, campo ou comando |
| 4 | Por que parou | A regra que exigiu a parada, em linguagem simples |
| 5 | O que não foi executado | Nenhuma derivação, nenhum Maven, nenhum módulo |
| 6 | Opções de correção | 2 ou 3 opções, com exemplo em cada uma |
| 7 | Sugestão | A opção recomendada e o motivo |
| 8 | Como retomar | O que corrigir e de onde recomeçar |
| 9 | O que não fazer | Proibições específicas do caso |
| 10 | Segurança | Não expor segredos, credenciais ou o contrato completo |

Regras de redação:

- Uma ideia por frase.
- Cada frase tem no máximo 20 palavras.
- Use voz ativa: "corrija", "salve", "recomece".
- Traduza a sigla ou o termo técnico na primeira aparição.
- Localize o problema pelo nome legível da seção e pelo caminho.
- Use linguagem neutra e factual; não culpe o operador.
- Dê um exemplo concreto em cada opção.

**Template canônico**

```text
---
> ## PARADA DURA — STOP-XXX
>
> **O que aconteceu:** fato objetivo, em uma frase curta.
> **Onde está:** arquivo, seção, campo ou comando — com nome legível.
> **Por que parou:** a regra em linguagem simples; se citar a seção, dê o nome dela.
> **O que não foi executado:** nada foi gerado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. opção acionável, com exemplo.
> 2. opção acionável, com exemplo.
> 3. opção acionável, quando existir.
>
> **Sugestão:** opção recomendada + motivo em uma linha.
> **Como retomar:** o que corrigir e de onde o procedimento recomeça.
> **O que não fazer:** proibições específicas do caso.
> **Segurança:** não exponha segredos, credenciais ou o contrato completo.
> **Dicionário:** `A1` (`05-referencias-normativas-do-procedimento/01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md`).
---
```

A linha `Dicionário` é adicional; não conta como um dos 10 campos.

Nenhum gate admite exceção, contorno ou tentativa de prosseguir.

O que um gate **admite** é a correção da entrada. Um gate acionado interrompe o fluxo e reporta o que falta. O operador pode fornecer a entrada que falta, e o procedimento recomeça do começo. Isso não é exceção — é o caminho normal. O que nenhum gate admite é **prosseguir** com o defeito presente.

## 1. O que fazer agora

1. Leia `llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`.
2. Siga a ordem indicada no índice.
3. Leia todos os arquivos marcados como obrigatórios antes de derivar ou executar.
4. Só então derive a entidade, os atributos e as flags.
5. Mostre a proveniência antes de executar.
6. Execute o Maven, valide o resultado e entregue o relatório.

## 2. Entradas externas permitidas

O spec é o único arquivo externo que você deve consumir. Ele contém:

- tipo de módulo (`RAIZ` ou `SECUNDARIO`);
- application name, no marcador `APPLICATION NAME`;
- package base, no marcador `PACKAGE BASE` (opcional);
- use-case;
- contrato JSON;
- pasta de destino da geração, na marcação `PASTA DE DESTINO`.

Nada disso é regra do archetype. São dados da geração. A pasta de destino pertence ao spec e **nunca** ao contrato.

### 2.1 Identidade da aplicação

- `APPLICATION NAME` é obrigatório e vem do spec.
- `APPLICATION NAME` nunca é derivado de `entity_name`.
- `PACKAGE BASE` explícito vence a convenção.
- Sem `PACKAGE BASE`, derive `ORG_DOMAIN + "." + application name sem hífens`.
- `ORG_DOMAIN` é a configuração fixa do produto: `br.com`.
- Application name válido: `^[a-z][a-z0-9]*(-[a-z0-9]+)*$`.
- Package base válido: `^[a-z][a-z0-9]*(\.[a-z][a-z0-9]*)+$`.
- Application name ausente ou inválido: pare com `STOP-IN-05`.
- `PACKAGE BASE` explícito inválido: pare com `STOP-IN-05`.
- `PACKAGE BASE` explícito inválido nunca cai na convenção.
- `spec_validada` entrega o package base resolvido.
