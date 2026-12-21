**Sequência**: `09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md` → `09-montagem-do-comando-maven/02-verificar-checklist-do-comando-maven.md` → `10-relato-do-contrato/01-relatar-proveniencia.md`
**Entradas**: `template_do_comando`
**Entrega**: `comando_maven`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Verificar o checklist do comando Maven antes de executar

## 1. Checklist

Antes de executar, confira o `template_do_comando`:

- [ ] `package` não contém o nome da entidade.
- [ ] `entity_name` está em PascalCase.
- [ ] `entity_package_name` está em minúsculas.
- [ ] `artifactId` é o application name.
- [ ] application name não é o entity_name em kebab-case.
- [ ] package base não termina com o entity_package_name.
- [ ] `entity_contract_file_path` usa barras normais.
- [ ] `enable_custom_entity_attributes` está coerente com os atributos.
- [ ] toda flag de `opcoes_de_flags` aparece com o valor final de `08/01`.
- [ ] a flag ligada por fechamento tem fonte `SPEC_OPTION_DERIVED` na proveniência.
- [ ] `outputDirectory` está presente, é absoluto e usa barras normais.

## 2. Regra de falha

- Se um item falhar, corrija a flag de entrada no prompt dono e monte o template de novo.
- Nunca edite o comando à mão para contornar um valor errado.
- O `comando_maven` entregue é o template que passou em todos os itens.

## 3. Consumidores

- `11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md` executa o `comando_maven`.
- `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` cita o `comando_maven` no resumo.
