# Contrato: mapa do procedimento

**Feature**: `034-fragmentar-prompts-inferencia-responsabilidade-unica`

O mapa (`01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`) é a fonte única do inventário e da ordem. Este contrato fixa o que ele precisa conter depois da fragmentação.

## Seções obrigatórias

1. **Inventário por pasta**: uma tabela por subpasta, com número, caminho, formato e categoria.
2. **Ordem global de execução**: lista numerada com o caminho completo de cada prompt.
3. **Regra de manutenção**: arquivo novo entra, arquivo removido sai.
4. **Regra de falha**: arquivo obrigatório ausente para com `STOP-ENV-02`.

## Regras

- **RM-01**: todo arquivo do procedimento aparece exatamente uma vez no inventário (FR-009).
- **RM-02**: a ordem global cita apenas prompts executáveis e documentos de enquadramento na sequência real de uso (FR-003).
- **RM-03**: a contagem declarada bate com os arquivos existentes em cada subpasta.
- **RM-04**: a distribuição declarada é `7 / 16 / 19 / 6 / 4` ao final da Fase 5.
- **RM-05**: nenhum caminho antigo permanece citado (FR-011).
- **RM-06**: os templates de contrato em JSON aparecem no inventário e ficam fora da ordem de execução, como já acontece hoje.

## Verificação

- Comparar a lista de arquivos do sistema de arquivos com o inventário: sem sobra nem falta.
- Comparar a ordem global com a sequência de `Sequência` de cada prompt.
- Procurar caminhos antigos no mapa: nenhum resultado.
