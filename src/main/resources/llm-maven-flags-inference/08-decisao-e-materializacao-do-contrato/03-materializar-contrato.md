**Sequência**: `08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md` → `08-decisao-e-materializacao-do-contrato/03-materializar-contrato.md` → `08-decisao-e-materializacao-do-contrato/04-emitir-caminho-do-contrato.md`
**Entradas**: `flags_validadas`; `contrato_validado`
**Entrega**: `contrato_materializado`
**Paradas**: `STOP-DER-04`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Materializar o contrato no disco

## 1. Forma canônica

A forma canônica é um JSON compacto:

- sem espaços e sem quebras de linha;
- chaves de objeto ordenadas recursivamente;
- arrays preservam a ordem;
- strings escapadas conforme JSON;
- números e booleanos literais;
- `null` literal.

Exemplo:

```json
{"attributes":{"ativo":true,"nome":"Maria"},"entity_name":"Cliente"}
```

## 2. Nome do arquivo

1. Calcule o SHA-256 da forma canônica em UTF-8.
2. Use o hexadecimal em minúsculas.
3. O nome do arquivo é:

```text
<sha256>.json
```

O nome é determinístico: o mesmo contrato produz o mesmo arquivo.

## 3. Diretório

Use, nesta ordem:

1. o diretório indicado pelo usuário;
2. o diretório de contratos do archetype:
   - Windows: `%LOCALAPPDATA%\eda-archetype\contracts`;
   - POSIX com `XDG_CACHE_HOME`: `$XDG_CACHE_HOME/eda-archetype/contracts`;
   - POSIX sem `XDG_CACHE_HOME`: `~/.cache/eda-archetype/contracts`.

Crie o diretório se ele não existir.

## 4. Conteúdo do arquivo

- Grave **a forma canônica de §1** no arquivo, em UTF-8.
- O arquivo gravado é byte a byte a forma canônica. Sem espaços, sem quebras de linha e com as chaves ordenadas recursivamente.
- A forma canônica é o que vai para o disco e o que é copiado para o projeto gerado. O SHA-256 de §2 é calculado sobre exatamente estes mesmos bytes.
- Não acrescente comentários, campos extras ou formatação posterior.
- O arquivo gravado é a fonte da cópia do pós-processador.

> **Por que "não reordene" não se aplica aqui:** a reordenação recursiva de chaves **é** a forma canônica. O que é proibido é reordenar de novo, reformatar ou reintroduzir espaçamento fora do §1. Gravar o contrato como o agente o recebeu produziria bytes diferentes do hash que dá nome ao arquivo.

## 5. Segredos

As regras de segurança da materialização estão em A4 (`13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`).

## 6. Antes da linha de comando

A materialização desta regra vem antes da command line. Se a materialização falhar, pare com STOP-DER-04.
