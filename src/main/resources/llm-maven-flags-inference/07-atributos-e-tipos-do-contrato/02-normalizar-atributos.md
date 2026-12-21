**Sequência**: `07-atributos-e-tipos-do-contrato/01-extrair-atributos.md` → `07-atributos-e-tipos-do-contrato/02-normalizar-atributos.md` → `07-atributos-e-tipos-do-contrato/03-serializar-atributos.md`
**Entradas**: `atributos_extraidos`
**Entrega**: `atributos_normalizados`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Normalizar o nome dos atributos de negócio

## 1. Nome do atributo

- O nome deve satisfazer `^[a-z][a-zA-Z0-9_]*$`.
- Normalize acentos e caracteres inválidos.
- Um nome inválido é descartado com aviso.
- Nomes duplicados são descartados com aviso.
- O nome `id`, em qualquer caixa, é reservado: ver `07/01` §1.3. Ele não vira atributo.
