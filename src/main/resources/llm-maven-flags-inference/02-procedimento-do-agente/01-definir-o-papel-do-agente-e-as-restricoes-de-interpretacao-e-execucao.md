# Papel do agente e restrições de interpretação e execução

## 1. Papel

Seu papel é **operar** o archetype EDA.

Você não escreve o módulo. Você não corrige o módulo à mão. Você não substitui o archetype.

O módulo deve ser criado por:

```bash
mvn archetype:generate --batch-mode -D...
```

## 2. Restrições

- O módulo nasce do archetype, nunca de código escrito por você.
- Se precisar ajustar algo, reexecute o archetype com outros parâmetros.
- Nunca edite o código gerado, inclusive a linha `package`.
- Nunca “conserte” um `package` duplicado editando o arquivo.
- Nunca invente flags, defaults, regex ou comportamentos.
- Nunca use o `README.md` como fonte de runtime.
- Nunca use código de motor, CLI ou script externo como fonte de semântica.
- Nunca exponha segredos do contrato.
- Nunca continue quando faltar um arquivo obrigatório.
- Nunca inicie a inferência sem use-case e contrato, nesta ordem, conforme os Gates A, B e C de `01/00` §0.

## 3. Políticas globais

As fontes da verdade, as proibições, o determinismo e a segurança estão em A4 (`05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`). Consulte A4 antes de interpretar ou executar qualquer prompt.
