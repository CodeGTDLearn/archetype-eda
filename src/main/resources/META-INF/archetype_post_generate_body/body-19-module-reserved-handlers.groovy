// -----------------------------------------------------------------------------

// BODY-19-MODULE-RESERVED-HANDLERS.GROOVY -----------------------------------
// RESERVED HANDLERS + CHILD FLOW --------------------------------------------
// The four reserved types are rejected in the dispatch (MOD-10). This body
// owns the domain-child branch: validate the parent and the sandbox, acquire
// the lock, open the journal, copy the four targets and clean the sandbox.
// Any failure rolls back what was created and leaves the parent unchanged.

if (module_flow == 'domain-child') {

    String module_child_owner = 'domain-child-' + new Date().time
    Map module_child_parent = null
    Map module_child_sandbox_info = null
    boolean module_child_lock_acquired = false
    boolean module_child_journal_opened = false
    Map module_child_copy_result = null

    try {

        module_child_parent = moduleChildValidateParent(
                module_child_parent_root,
                module_child_pom_path,
                module_child_destination,
                module_child_domain_folder,
                enable_folder_src_test_java)

        module_child_sandbox_info = moduleChildValidateSandbox(
                module_child_destination,
                module_sandbox_temp_root,
                module_child_parent_root)

        moduleChildAcquireLock(module_sandbox_lock_file, module_child_owner)
        module_child_lock_acquired = true

        moduleChildOpenJournal(module_sandbox_journal_file, module_child_owner)
        module_child_journal_opened = true

        module_child_copy_result = moduleChildCopy(
                module_child_parent,
                module_child_sandbox_info,
                module_child_domain_folder,
                module_sandbox_journal_file,
                module_child_exclusions)

        moduleChildRewritePackages(
                module_child_parent,
                module_child_copy_result,
                module_sandbox_journal_file)

        moduleChildRewriteContract(
                module_child_parent,
                module_child_copy_result,
                module_child_domain_folder,
                module_sandbox_journal_file)

        moduleChildJournalState(module_sandbox_journal_file, 'done')

    } catch (Throwable module_child_failure) {

        if (module_child_journal_opened) {
            moduleChildRollback(module_sandbox_journal_file)
        }
        moduleChildCleanupSandbox(module_child_destination, module_sandbox_temp_root, module_child_parent_root, false)
        if (module_child_lock_acquired) {
            moduleChildReleaseLock(module_sandbox_lock_file, module_child_owner)
        }
        if (module_child_journal_opened && module_sandbox_journal_file != null &&
                module_sandbox_journal_file.toFile().isFile()) {
            module_sandbox_journal_file.toFile().delete()
        }
        throw module_child_failure
    }

    moduleChildCleanupSandbox(module_child_destination, module_sandbox_temp_root, module_child_parent_root)

    boolean module_child_lock_removed = module_child_lock_acquired &&
            moduleChildReleaseLock(module_sandbox_lock_file, module_child_owner)

    boolean module_child_journal_removed = module_sandbox_journal_file != null &&
            module_sandbox_journal_file.toFile().isFile() &&
            module_sandbox_journal_file.toFile().delete()

    String module_child_manual_steps = 'ajustar a classe de inicializacao do root; ajustar o pom do pai; ' +
            'conectar rotas e beans; criar ou ajustar o schema do banco; rodar mvn test no pai; ' +
            'regenerar raizes antigas sem o marcador'

    log_text += "\nMODULE_REPORT: moduleType=domain-child targets=" +
            module_child_copy_result.targets.join(',') +
            " fileCount=" + module_child_copy_result.fileCount +
            " contractPath=" + module_child_copy_result.contractFile +
            " sandboxPath=" + module_child_destination +
            " lockRemoved=" + module_child_lock_removed +
            " journalRemoved=" + module_child_journal_removed +
            " manualSteps=" + module_child_manual_steps + "\n"
}