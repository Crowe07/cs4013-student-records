package ie.ul.records.repository;

import ie.ul.records.model.ModuleResult;
import java.io.IOException;
import java.util.List;

/**
 * Defines operations for storing and retrieving module results.
 */
public interface ResultRepository {

    /**
     * Adds a new module result.
     *
     * @param result the result to store
     * @return true if added, false if duplicate
     * @throws IOException if a file operation fails
     */
    boolean add(ModuleResult result) throws IOException;

    /**
     * Retrieves results belonging to a registration.
     *
     * @param registrationId the registration identifier
     * @return list of matching module results
     * @throws IOException if a file operation fails
     */
    List<ModuleResult> findByRegistrationId(
            String registrationId) throws IOException;
}