# Contract: Documentação e Catálogo

**Feature**: `021-c2-modular-monolith-domain-part3-single-source-templates`
**Plan**: [../plan.md](../plan.md)
**Research**: [../research.md](../research.md)
**Data model**: [../data-model.md](../data-model.md)

## 1. Teste de consistência do README

O `ReadmeConsistencyTest` é a guarda contra documentação que promete o que o produto não entrega. A feature muda somente a cláusula de termos da seção `Archetype Parcial`.

### Antes da Fase 6

A verificação 3.9.11 proíbe, entre outros:

```groovy
!text.contains("Fase 3") &&
!text.contains("Fase 4") &&
!text.toLowerCase().contains("fonte única de modelos") &&
!text.toLowerCase().contains("oráculo de paridade")
```

### Depois da Fase 6

```groovy
!text.contains("Fase 3") &&
!text.contains("Fase 4") &&
!text.toLowerCase().contains("oráculo de paridade")
```

Regras:

- "fonte única de modelos" passa a ser permitido.
- "Fase 3" continua proibido. A spec só autoriza o termo "fonte única de modelos"; o README documenta o mecanismo, não o rótulo da fase do roadmap.
- "Fase 4" continua proibido.
- "oráculo de paridade" continua proibido.
- As demais verificações do README não mudam.

### Verificações negativas

| Texto inserido | Resultado esperado |
|---|---|
| `fonte única de modelos` | passa |
| `Fase 3` | falha |
| `Fase 4` | falha |
| `oráculo de paridade` | falha |

As inserções são feitas em uma cópia temporária; o README real só muda na Fase 7.

## 2. Seção `Archetype Parcial`

A seção existente já documenta:

- o artefato `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`;
- a instalação depois do shell;
- o catálogo de 9 opções e 2 filesets;
- o contrato por funcionalidade;
- o merge do POM mínimo;
- o identificador sentinela;
- o `outputDirectory`;
- a ordem dos parâmetros e o exemplo de comando.

A Fase 7 acrescenta um item com:

- a origem única dos 14 modelos no shell;
- a cópia de 13 modelos e a transformação da entidade;
- a ausência de cópias locais;
- a guarda que detecta divergência;
- a forma do leitor do contrato e o mesmo recurso;
- a derivação no build, antes do empacotamento.

### Termos permitidos

- `fonte única de modelos`
- `14 modelos`
- `13 idênticos`
- `entidade transformada`
- `0 cópias locais`
- `guarda de divergência`
- `ContractJson`
- `contrato por funcionalidade`

### Termos proibidos

- `Fase 3`
- `Fase 4`
- `oráculo de paridade`
- contagem de verificações
- promessa de paridade byte a byte das saídas geradas

## 3. Texto de referência

O item da Fase 7 deve ser simples e direto. Um exemplo de conteúdo, não de redação obrigatória:

> **Fonte única dos modelos:** os 14 modelos do parcial vêm da árvore do shell.
> O build do parcial copia 13 modelos sem alteração e transforma apenas a entidade,
> removendo os trechos de autenticação e ajustando a condição dos acessórios.
> Não há cópias locais. Uma guarda falha se uma cópia voltar ou se a transformação
> divergir. O `ContractJson` usa a mesma forma de localização do shell e resolve o
> mesmo contrato por funcionalidade.

Regras de redação:

- linguagem simples, direta e objetiva;
- frases curtas;
- voz ativa;
- sem mencionar a fase do roadmap;
- sem prometer a Fase 4 do roadmap;
- sem publicar contagem de verificações.

## 4. Catálogo

### Shell

| Item | Valor |
|---|---:|
| Opções | 35 |
| Filesets | 18 |
| Opções novas | 0 |

### Parcial

| Item | Valor |
|---|---:|
| Opções | 9 |
| Filesets | 2 |
| Opções novas | 0 |

As 9 opções do parcial são:

```text
entity_name
entity_package_name
enable_custom_entity_attributes
custom_entity_attributes_list
custom_entity_attribute_imports
contract_enum_definitions
contract_nested_type_definitions
entity_contract_file_path
enable_lombok_support
```

Os 2 filesets são:

```text
fileset-19-partial-src-main-java.xml
fileset-20-partial-src-test-java.xml
```

A derivação não adiciona opção nem fileset. Ela não muda o catálogo do shell nem o do parcial.

## 5. Documentação histórica

Não podem ser alterados:

- `specs/_archive/`;
- specs de ciclos anteriores (001 a 017);
- contratos antigos;
- registros de bugs;
- `graphify-out/`.

A documentação corrente que pode mudar:

- `README.md`, seção `Archetype Parcial`;
- `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`.

## 6. Aceite

- [ ] O `ReadmeConsistencyTest` permite "fonte única de modelos".
- [ ] O `ReadmeConsistencyTest` proíbe "Fase 3".
- [ ] O `ReadmeConsistencyTest` proíbe "Fase 4".
- [ ] O `ReadmeConsistencyTest` proíbe "oráculo de paridade".
- [ ] O README não muda na Fase 6.
- [ ] O README muda somente na seção `Archetype Parcial` na Fase 7.
- [ ] A seção documenta a origem, a transformação, a ausência de cópias e a guarda.
- [ ] O shell mantém 35 opções e 18 filesets.
- [ ] O parcial mantém 9 opções e 2 filesets.
- [ ] Nenhuma opção nova.
- [ ] A documentação histórica não muda.

## 7. Fora deste contrato

- Documentar a Fase 4 do roadmap.
- Publicar a paridade byte a byte das saídas.
- Publicar contagem de verificações.
- Alterar o catálogo.
- Reescrever a documentação histórica.
