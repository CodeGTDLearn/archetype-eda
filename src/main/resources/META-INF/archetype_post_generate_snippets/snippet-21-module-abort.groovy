// -----------------------------------------------------------------------------

// SNIPPET-21-MODULE-ABORT.GROOVY ---------------------------------------------
// MODULE ABORT TABLE ---------------------------------------------------------
// Single owner of the MOD-01..MOD-12 vocabulary. The dispatch and the child
// handler call abortModule(code, detail); the message keeps the shape
// `ERRO [<detail>] <code>`, which the tests assert.

def module_abort_codes = [
        'MOD-01': 'destino sem pom.xml acima',
        'MOD-02': 'primeiro pom nao e domain-root ou coordenadas ausentes',
        'MOD-03': 'diretorio do dominio ausente',
        'MOD-04': 'diretorios de topo ja existem',
        'MOD-05': 'sandbox invalido',
        'MOD-06': 'arquivos alvo ja existem',
        'MOD-07': 'lock ativo de outra execucao',
        'MOD-08': 'journal orfao ou lock alheio',
        'MOD-09': 'falha de limpeza do sandbox',
        'MOD-10': 'tipo reservado',
        'MOD-11': 'tipo desconhecido',
        'MOD-12': 'flag de testes desligada, dependencias ausentes ou arvore obrigatoria incompleta'
]

/**
 * Aborts the generation with `<code>` and the human-readable `<detail>`.
 * Kept literal on purpose: a script method cannot see script-local variables.
 */
def abortModule(String code, String detail) {
    String text = (detail == null) ? '' : detail.trim()
    throw new IllegalStateException("ERRO [" + text + "] " + code)
}