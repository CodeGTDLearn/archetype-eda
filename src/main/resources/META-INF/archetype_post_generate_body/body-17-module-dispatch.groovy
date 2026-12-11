// -----------------------------------------------------------------------------

// BODY-17-MODULE-DISPATCH.GROOVY --------------------------------------------
// MODULE TYPE DISPATCH -------------------------------------------------------
// Reads the normalised value, rejects the four reserved types (MOD-10) and
// any unknown value (MOD-11) and leaves the flow to the handlers.
//
// The report is printed by body-11-footer, which is composed AFTER the
// handlers: the handler runs first.

def module_type_value = module_type_normalize(module_type)

if (module_type_reserved.contains(module_type_value)) {
    abortModule('MOD-10', module_type_value)
}

if (!module_type_values.contains(module_type_value)) {
    abortModule('MOD-11', module_type_value + ' - valores permitidos: ' + module_type_values.join(', '))
}

def module_flow = (module_type_value == 'domain-child') ? 'domain-child' : 'domain-root'