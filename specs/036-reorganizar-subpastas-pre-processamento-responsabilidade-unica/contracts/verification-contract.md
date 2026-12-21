# Contrato: verificação, JAR instalado e não regressão

**Feature**: `036-reorganizar-subpastas-pre-processamento-responsabilidade-unica`

Este contrato fixa as provas objetivas de aceite da reorganização. Não cria suíte nova nem dependência nova: reutiliza as verificações e os cenários existentes do projeto.

## 1. Verificações de conteúdo e estrutura

- **VC-01**: os 6 JSON de templates de contrato têm hash idêntico ao original antes e depois; a pasta pode mudar de nome/número (FR-007, SC-007).
- **VC-02**: todos os arquivos estão na subpasta da sua categoria; nenhuma subpasta está vazia; cada arquivo aparece uma única vez no mapa e no inventário (FR-001, FR-002, FR-008, FR-011).
- **VC-03**: numeração de subpastas e arquivos é contínua a partir de `01`, sem lacunas, com dois dígitos e igual à ordem real do mapa (FR-004, SC-003).
- **VC-04**: 0 referência cruzada aponta para caminho inexistente; 0 caminho antigo em uso operacional no trajeto prompts/mapa/README/testes (FR-010, FR-020; SC-005, SC-010).
- **VC-05**: o diff dos prompts contém apenas tokens de caminho/referência; regras e textos normativos permanecem iguais (FR-012).
- **VC-06**: o mapa e o README publicam contagens e distribuição iguais às da árvore real (FR-011, FR-013; SC-006).
- **VC-07**: em falha simulada de movimentação/colisão, a árvore final é idêntica à anterior e 0 estado parcial permanece (FR-021, SC-013).

## 2. Suítes e build

- **VC-08**: executar `mvn -B clean test` na raiz do projeto e obter sucesso, com todas as suítes de contrato atualizadas para a árvore nova.
- **VC-09**: manter 0 alteração no catálogo de flags, nas regras de negócio, no pós-processador, nos templates Java e na constitution (FR-014, SC-007).
- **VC-10**: não editar `graphify-out/`, `target/` ou caches de extensão; eles ficam fora do trajeto de aceite (FR-019).

## 3. JAR instalado

- **VC-11**: antes de concluir, reinstalar o artefato com construção limpa: `mvn -B clean install "-Darchetype.test.skip=true"` (Princípio VI da constitution).
- **VC-12**: conferir o JAR instalado no repositório local: a árvore nova de subpastas e arquivos está presente e 0 caminho antigo em uso operacional permanece (FR-022, SC-014).
- **VC-13**: executar também `mvn -B test "-Deda.verify.installed.jar=true"` quando a checagem de contrato do JAR instalado estiver disponível, e obter sucesso.

## 4. Não regressão da geração

- **VC-14**: executar os cenários de geração existentes com a mesma spec de entrada e as mesmas flags antes e depois da reorganização; comparar estrutura de pastas do módulo gerado, contrato materializado e linha de comando.
- **VC-15**: considerar o resultado equivalente; 0 divergência é aceita (FR-015, SC-009).
- **VC-16**: o procedimento continua executável pelo agente de código do início ao fim, arquivo por arquivo, na ordem progressiva nova, sem instrução fora dos arquivos do procedimento (FR-017, SC-011).

## 5. Ordem de execução das provas na Fase 6

1. Conferir hash dos 6 JSON, árvore, numeração, mapa e referências (VC-01 a VC-07).
2. Executar `mvn -B clean test` (VC-08).
3. Reinstalar o JAR e conferir o artefato instalado (VC-11 a VC-13).
4. Comparar os cenários de geração antes/depois (VC-14, VC-15).
5. Confirmar escopo e procedimento íntegro (VC-09, VC-10, VC-16).

Prova: FR-007, FR-010, FR-011, FR-012, FR-013, FR-014, FR-015, FR-017, FR-018, FR-019, FR-020, FR-021, FR-022; SC-003 a SC-011, SC-013, SC-014.
