// -----------------------------------------------------------------------------

// BODY-08-MODULE-TYPE-VARIABLES.GROOVY --------------------------------------
// MODULE TYPE DATA -----------------------------------------------------------
// Owns the vocabulary of the `moduleType` flag: the six allowed values, the
// two implemented values and the four reserved values, besides the
// normalisation used by the dispatch.
//
// The VALUE itself is bound by variables-37-module_type.groovy (the binding
// layer): `module_type` is the internal alias of the `moduleType` flag.

def module_type_values = [
        'domain-root',
        'domain-child',
        'maven-root',
        'maven-child',
        'microservice-root',
        'microservice-child'
]

def module_type_implemented = [
        'domain-root',
        'domain-child'
]

def module_type_reserved = [
        'maven-root',
        'maven-child',
        'microservice-root',
        'microservice-child'
]

/**
 * Normalises the module type: an absent/blank value (the binding turns a
 * missing property into the string 'null') falls back to domain-root.
 * Kept literal on purpose: a script method cannot see script-local variables.
 */
def module_type_normalize(Object raw) {
    String value = (raw == null) ? '' : raw.toString().trim()
    if (value.isEmpty() || value == 'null') return 'domain-root'
    return value
}