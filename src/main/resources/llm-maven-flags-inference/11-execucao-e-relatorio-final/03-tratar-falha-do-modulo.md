**Sequência**: `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md` → `11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md` → `11-execucao-e-relatorio-final/04-classificar-entregaveis.md`
**Entradas**: `modulo_gerado`; `modulo_verificado`
**Entrega**: `diagnostico_de_falha`
**Paradas**: `STOP-EXEC-01`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Tratar a falha do módulo gerado

## 1. Em caso de falha

As falhas nunca são suprimidas pelos switches de relatório: exiba sempre o comando executado, a saída relevante e o diagnóstico detalhado.

- Com o switch `relatorio_verificacao_pos_geracao` ligado, o diagnóstico detalhado entra no bloco de verificação.
- Com o switch `relatorio_verificacao_pos_geracao` desligado, o diagnóstico detalhado permanece como mensagem de erro ou parada obrigatória.
- Não edite o código gerado.
- Reporte o comando executado.
- Reporte a saída relevante.
- Corrija a flag de entrada e reexecute do zero.
- Se a falha vier do catálogo ou do pós-processador, pare com STOP-EXEC-01 e reporte o JAR como incompleto.

## 2. Se o resultado estiver errado

- Reexecute o archetype do zero.
- Corrija a flag de entrada, não o arquivo gerado.
- Reporte o comando antigo e o novo, independentemente dos switches.

## 3. Consumidores

- `11-execucao-e-relatorio-final/04-classificar-entregaveis.md` recebe `diagnostico_de_falha` vazio quando a verificação passou.
- `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` inclui o diagnóstico nos avisos e pendências.
