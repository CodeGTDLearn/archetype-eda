**Sequência**: `08-decisao-e-materializacao-do-contrato/03-materializar-contrato.md` → `08-decisao-e-materializacao-do-contrato/04-emitir-caminho-do-contrato.md` → `09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md`
**Entradas**: `contrato_materializado`; `destino_validado`
**Entrega**: `caminho_do_contrato`
**Paradas**: `STOP-IN-02`, `STOP-DER-04`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Emitir o caminho do contrato e decidir sua cópia para o módulo

## 1. Caminho emitido

- `entity_contract_file_path` recebe o caminho absoluto do arquivo.
- Emita com barras normais (`/`), nunca com barras invertidas.
- A fonte é `CONTRACT_DERIVED`.
- Se a materialização falhar, pare com STOP-DER-04 e reporte: não use `none`.
- O caminho é parte da identidade da geração: mudar o diretório muda o caminho emitido.

## 2. Cópia no projeto gerado

O pós-processador copia o contrato para:

```text
src/test/resources/contracts/<dominio>/contract.json
```

Somente quando:

- `entity_contract_file_path` existe e não é `none`; e
- `enable_folder_src_test_java=true`.

A cópia é byte a byte igual ao arquivo materializado.

Se o arquivo de origem não existir:

- o pós-processador avisa;
- a geração continua;
- o relatório registra a ausência.

## 3. Validação

- `entity_contract_file_path` deve satisfazer `^[^\r\n]*\.json$`: `none` é valor do catálogo, fora deste procedimento.
- O caminho não pode conter quebra de linha.
- O caminho não pode apontar para diretório.
- O caminho precisa ser **absoluto**: um caminho relativo é recusado com aviso, mesmo que case com a regex do catálogo. Pare com STOP-DER-04.
- O arquivo precisa ser JSON válido com raiz objeto.
- O SHA-256 de `08/03` §2 é calculado sobre a forma canônica; o arquivo gravado tem esses mesmos bytes. Se os bytes do disco divergirem da forma canônica, regrave antes de emitir o caminho.

## 4. Checklist das propriedades

### 4.1 `entity_contract_file_path`

- Caminho do arquivo `.json`.
- Use barras normais (`/`), nunca barras invertidas.
- O caminho precisa ser absoluto; se não for ou a gravação falhar, pare com STOP-DER-04.
- Nunca use `none`: sem contrato, pare com STOP-IN-02 pelo Gate B de `01/01` §2.
- O pós-processador copia o arquivo apenas quando `enable_folder_src_test_java=true`.

### 4.2 `enable_folder_src_test_java`

- `true` quando o contrato precisar ser copiado para o módulo.
- `false` quando a árvore de testes não for mantida.
