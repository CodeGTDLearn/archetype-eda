**Sequência**: `03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md` → `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` → `02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md`
**Entradas**: `flags_validadas`; `contrato_validado`; `destino_validado`
**Entrega**: `contrato_materializado`
**Paradas**: `STOP-DER-04`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Materializar o contrato, emitir seu caminho e decidir sua cópia para o módulo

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

> **Por que "não reordene" não se aplica aqui:** a reordenação recursiva de chaves **é** a forma canônica. O que é proibido é reordenar de novo, reformatar ou reintroduzir espaçamento fora do §1. Gogar o contrato como o agente o recebeu produziria bytes diferentes do hash que dá nome ao arquivo.

## 5. Caminho emitido

- `entity_contract_file_path` recebe o caminho absoluto do arquivo.
- Emita com barras normais (`/`), nunca com barras invertidas.
- A fonte é `CONTRACT_DERIVED`.
- Se a materialização falhar, pare com STOP-DER-04 e reporte: não use `none`.
- O caminho é parte da identidade da geração: mudar o diretório muda o caminho emitido.

## 6. Cópia no projeto gerado

O pós-processador copia o contrato para:

```text
src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json
```

Cada funcionalidade tem seu próprio contrato. Um contrato existente não é
sobrescrito.

Somente quando:

- `entity_contract_file_path` existe e não é `none`; e
- `enable_folder_src_test_java=true`.

A cópia é byte a byte igual ao arquivo materializado.

Se o arquivo de origem não existir:

- o pós-processador avisa;
- a geração continua;
- o relatório registra a ausência.

## 7. Validação

- `entity_contract_file_path` deve satisfazer `^[^\r\n]*\.json$`: `none` é valor do catálogo, fora deste procedimento.
- O caminho não pode conter quebra de linha.
- O caminho não pode apontar para diretório.
- O caminho precisa ser **absoluto**: um caminho relativo é recusado com aviso, mesmo que case com a regex do catálogo. Pare com STOP-DER-04.
- O arquivo precisa ser JSON válido com raiz objeto.
- O SHA-256 do §2 é calculado sobre a forma canônica; o arquivo gravado tem esses mesmos bytes. Se os bytes do disco divergirem da forma canônica, regrave antes de emitir o caminho.

## 8. Segredos

As regras de segurança da materialização estão em A4 (`05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`).

## 9. Checklist das propriedades

### `entity_contract_file_path`

- Caminho do arquivo `.json`.
- Use barras normais (`/`), nunca barras invertidas.
- O caminho precisa ser absoluto; se não for ou a gravação falhar, pare com STOP-DER-04.
- Nunca use `none`: sem contrato, pare com STOP-IN-02 pelo Gate B de `01/00` §0.
- O pós-processador copia o arquivo apenas quando `enable_folder_src_test_java=true`.

### `enable_folder_src_test_java`

- `true` quando o contrato precisar ser copiado para o módulo.
- `false` quando a árvore de testes não for mantida.

## 10. Antes da linha de comando

A materialização desta regra vem antes da command line. Se a materialização falhar, pare com STOP-DER-04.
