# Contrato: Interface dos Prompts Executáveis

**Feature**: `017-recompose-procedure-files`
**Fonte de verdade**: [spec.md](../spec.md), FR-011 e FR-012
**Data**: 2026-12-02

## Aplicação

Este contrato vale para os 17 prompts executáveis do procedimento. Os 2 documentos de enquadramento (o mapa e o papel do agente) e as 4 referências normativas não usam este cabeçalho.

## Cinco campos obrigatórios

Todo prompt executável começa com os cinco campos abaixo, nesta ordem:

```text
**Sequência**: <anterior> → <atual> → <próximo>
**Entradas**: <valor nomeado 1>; <valor nomeado 2>; ...
**Entrega**: <valor ou artefato nomeado>
**Paradas**: <código 1>, <código 2> ou "Nenhuma"
**Referências normativas**: <caminho A1–A4> ou "Nenhuma"
```

### Sequência

- Formato: caminho anterior → caminho atual → caminho próximo.
- O primeiro prompt usa `início` como anterior.
- O último prompt usa `fim` como próximo.
- Os caminhos são relativos à raiz `llm-maven-flags-inference/`.
- A sequência do cabeçalho deve coincidir com a ordem global do mapa.

### Entradas

- Lista de valores nomeados que o prompt consome.
- Cada entrada tem um nome estável, como `spec_validada`, `destino`, `catalogo` ou `contrato_materializado`.
- Uma entrada não pode ser um caminho de arquivo sem nome lógico.

### Entrega

- Um único valor ou artefato nomeado que o prompt produz.
- Exemplos: `flags_validadas`, `comando_maven`, `modulo_gerado`, `relatorio_final`.
- A entrega de um prompt deve ser consumível pelo próximo, quando houver dependência.

### Paradas

- Lista de códigos de parada do catálogo A2.
- Use `Nenhuma` quando o prompt não introduz parada própria.
- Não invente código; use apenas os 18 códigos preservados.

### Referências normativas

- Lista de caminhos das referências A1–A4 que o prompt consulta.
- Use `Nenhuma` quando o prompt não consulta referência normativa.
- O caminho é o do arquivo em `05-referencias-normativas-do-procedimento/`.

## Regras de conteúdo

- Nenhum campo pode ficar vazio.
- O prompt não repete o conteúdo de outro dono; apenas referencia.
- Somente `02/04` contém o template completo `mvn ...:generate`.
- `02/05` consome `comando_maven` e não reproduz o template.
- `03/01` é o único dono da classificação das chaves.
- `03/03` é o único dono da regra do id.
- `03/04` é o único dono dos nomes por tipo, enums, imports e FQNs.
- `03/05` é o único dono do modelo dos objetos aninhados e da ordem dos objetos.
- `03/06` é o único dono dos três formatos serializados e da ordem de serialização.
- `03/07` é o único dono da precedência, allowlist e conflitos.
- `03/08` é o único dono da regex, tabela crítica e coerência.
- `03/09` é o único dono da materialização, caminho e cópia.
- `03/10` é o único dono da proveniência e das fontes descartadas.

## Exemplo de cabeçalho

```text
**Sequência**: `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` → `02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` → `03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md`
**Entradas**: `contrato_validado`; `destino`; `catalogo`
**Entrega**: `contrato_materializado`
**Paradas**: `STOP-CONTRATO-INVALIDO`
**Referências normativas**: `05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md`
```

## Verificação

- Ler os 17 prompts e exigir os cinco campos.
- Exigir `início` no primeiro e `fim` no último.
- Comparar a sequência com o mapa e exigir igualdade.
- Procurar template `mvn ...:generate` fora de `02/04` e exigir 0 ocorrências.
- Procurar classificação fora de `03/01`, id fora de `03/03`, formatos fora de `03/06` e precedência fora de `03/07`.
- Exigir que os códigos de parada citados existam em A2.
