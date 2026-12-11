// -----------------------------------------------------------------------------

// VARIABLES-40-MODULE_SANDBOX.GROOVY -----------------------------------------
// DERIVED: sandbox, lock and journal paths (no public flag).
def module_sandbox = [
        path       : module_sandbox_path,
        canonical  : module_sandbox_canonical_path,
        name       : module_sandbox_name,
        parent     : module_sandbox_parent,
        tempRoot   : module_sandbox_temp_root,
        lockFile   : module_sandbox_lock_file,
        journalFile: module_sandbox_journal_file
]