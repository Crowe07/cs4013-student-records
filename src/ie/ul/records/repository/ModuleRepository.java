package ie.ul.records.repository;

import ie.ul.records.model.Module;
import java.io.IOException;
import java.util.List;

/**
 * Defines the operations used to store and retrieve modules.
 */
public interface ModuleRepository {

    /**
     * Adds a module if its code does not already exist.
     *
     * @param module the module to add
     * @return true if added, false if duplicate
     * @throws IOException if a file operation fails
     */
    boolean add(Module module) throws IOException;

    /**
     * Searches for a module using its module code.
     *
     * @param moduleCode the code to search for
     * @return the matching module or null if not found
     * @throws IOException if a file operation fails
     */
    Module findByCode(String moduleCode) throws IOException;

    /**
     * Retrieves all stored modules.
     *
     * @return list of modules
     * @throws IOException if a file operation fails
     */
    List<Module> findAll() throws IOException;
}