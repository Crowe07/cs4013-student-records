package ie.ul.records.repository;

import ie.ul.records.model.ModuleResult;
import java.io.IOException;
import java.util.List;

public interface ResultRepository {

    boolean add(ModuleResult result) throws IOException;

    List<ModuleResult> findByRegistrationId(
        String registrationId
    ) throws IOException;
}