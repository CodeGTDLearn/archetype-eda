// -----------------------------------------------------------------------------

// BODY-18-MODULE-ROOT-HANDLER.GROOVY ----------------------------------------
// ROOT HANDLER ---------------------------------------------------------------
// The domain-root flow is the historical flow: the generation already wrote
// the module. The handler only prepares the report; body-11-footer prints it
// AFTER this body (the report must come after the handler).

if (module_flow == 'domain-root') {

    def module_report = [
            moduleType     : 'domain-root',
            targets        : [],
            fileCount      : 0,
            contractPath   : null,
            sandboxPath    : null,
            lockRemoved    : false,
            journalRemoved : false,
            manualSteps    : []
    ]

    log_text += "\nMODULE_REPORT: moduleType=domain-root targets=0 fileCount=0 " +
            "contractPath=none sandboxPath=none lockRemoved=false journalRemoved=false\n"
}