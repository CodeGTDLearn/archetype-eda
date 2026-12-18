**Sequência**: `03-regras-de-formacao-do-contrato/04-extrair-atributos.md` → `03-regras-de-formacao-do-contrato/05-normalizar-atributos.md` → `03-regras-de-formacao-do-contrato/06-serializar-atributos.md`
**Entradas**: `atributos_extraidos`
**Entrega**: `atributos_normalizados`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Normalizar o nome dos atributos de negócio

## 1. Nome do atributo

- O nome deve satisfazer `^[a-z][a-zA-Z0-9_]*$`.
- Normalize acentos e caracteres inválidos.
- Um nome inválido é descartado com aviso.
- Nomes duplicados são descartados com aviso.
- O nome `id`, em qualquer caixa, é reservado: ver `03/04` §1.3. Ele não vira atributo.
