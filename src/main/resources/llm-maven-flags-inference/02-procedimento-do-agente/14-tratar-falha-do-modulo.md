**Sequência**: `02-procedimento-do-agente/13-verificar-modulo-gerado.md` → `02-procedimento-do-agente/14-tratar-falha-do-modulo.md` → `02-procedimento-do-agente/15-classificar-entregaveis.md`
**Entradas**: `modulo_gerado`; `modulo_verificado`
**Entrega**: `diagnostico_de_falha`
**Paradas**: `STOP-EXEC-01`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Tratar a falha do módulo gerado

## 1. Em caso de falha

- Não edite o código gerado.
- Reporte o comando executado.
- Reporte a saída relevante.
- Corrija a flag de entrada e reexecute do zero.
- Se a falha vier do catálogo ou do pós-processador, pare com STOP-EXEC-01 e reporte o JAR como incompleto.

## 2. Se o resultado estiver errado

- Reexecute o archetype do zero.
- Corrija a flag de entrada, não o arquivo gerado.
- Reporte o comando antigo e o novo.

## 3. Consumidores

- `02-procedimento-do-agente/15-classificar-entregaveis.md` recebe `diagnostico_de_falha` vazio quando a verificação passou.
- `02-procedimento-do-agente/16-emitir-relatorio-final.md` inclui o diagnóstico nos avisos e pendências.
