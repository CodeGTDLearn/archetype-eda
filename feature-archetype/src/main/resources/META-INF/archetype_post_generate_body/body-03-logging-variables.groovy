// -----------------------------------------------------------------------------

// BODY-03-LOGGING-VARIABLES.GROOVY ------------------------------------------
// LOG INFRASTRUCTURE ----------------------------------------------------------
// Owns the report buffer of the partial post-processor. The fragments append
// their findings to `log_text`; the footer closes the report.

def log_text_header =
        "\n\n\n-------------------------------------------------------------------------------\n" +
                "\n-------- POS-PROCESSOR  -  EDa-FEATURE-ARCHETYPE LOG:  STARTING --------------\n" +
                "\n-------------------------------------------------------------------------------\n" +
                "\n\n"

def log_text_footer =
        "\n\n\n-------------------------------------------------------------------------------\n" +
                "\n--------- POS-PROCESSOR  -  EDa-FEATURE-ARCHETYPE LOG:  ENDING ---------------\n" +
                "\n-------------------------------------------------------------------------------\n" +
                "\n\n\n\n\n"

def log_text = log_text_header

// LOG SWITCH ----------------------------------------------------------------
// Internal property of the partial post-processor. It is NOT a catalog option:
// there is no entry for it in the metadata.

def boolean partialPostGenerateLogEnabled() {
    return System.getProperty('eda.feature.post.generate.log', 'false').toBoolean()
}
