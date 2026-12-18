# Contrato: arquivo de prompt

**Feature**: `034-fragmentar-prompts-inferencia-responsabilidade-unica`

Todo prompt Markdown do procedimento segue este formato. O contrato é verificado por leitura, não por código.

## Cabeçalho obrigatório

```text
**Sequência**: `<prompt anterior>` → `<este prompt>` → `<próximo prompt>`
**Entradas**: `<o que recebe>`
**Entrega**: `<o que produz>`
**Paradas**: `<códigos ou "Nenhuma">`
**Referências normativas**: `<caminhos>`
```

## Regras

- **RC-01**: o campo `Sequência` cita o antecessor e o sucessor reais, conforme o mapa.
- **RC-02**: `Entradas` e `Entrega` são obrigatórios e verificáveis (FR-016).
- **RC-03**: `Entrega` nomeia um único artefato de saída ou uma única decisão.
- **RC-04**: `Paradas` lista apenas códigos do catálogo (`05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`).
- **RC-05**: o título do arquivo anuncia o mesmo assunto do campo `Entrega` (FR-002).
- **RC-06**: o corpo não reimplementa regra de outro prompt; quando precisa, cita o caminho (FR-006).
- **RC-07**: o nome do arquivo usa numeral de dois dígitos, hífen e texto em minúsculas, sem acento.

## Exemplo válido

```text
**Sequência**: `03-regras-de-formacao-do-contrato/02-resolver-nome-da-entidade.md` → `03-regras-de-formacao-do-contrato/03-resolver-pacote-da-entidade.md`
**Entradas**: `chaves_classificadas`
**Entrega**: `pacote_da_entidade`
**Paradas**: `STOP-CONTRACT-04`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`
```

## Exemplo inválido

```text
**Entrega**: contrato validado, command line gerada e relatório final
```

Motivo: três entregas em um prompt, o que viola RC-03 e FR-001.
