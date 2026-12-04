// -----------------------------------------------------------------------------

// BODY-04-GLOBAL-VARIABLES.GROOVY -------------------------------------------
// DOMAIN CONSTANTS ------------------------------------------------------------
// `project_package` is the base package with slashes, ready to be resolved as
// a folder. `entity_folder` is the simple package of the new functionality.

def project_package = "${properties?.package}".replace('.', '/')

def entity_folder = "${properties?.entity_package_name}"
