package ie.ul.records.repository;

import ie.ul.records.model.Registration;
import java.io.IOException;
import java.util.List;

/**
 * Defines operations for storing and getting registrations
 */

public interface RegistrationRepository {

    boolean add(Registration registration) throws IOException;

    Registration findById(String registrationId) throws IOException;

    List<Registration> findByStudentId(String studentId) throws IOException;

    List<Registration> findAll() throws IOException;
}