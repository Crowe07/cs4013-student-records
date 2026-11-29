package ie.ul.records.repository;

import java.io.IOException;
import java.util.List;

/**
 * Defines operations for retrieving modules assigned
 * to a programme.
 */
public interface ProgrammeModuleRepository {

    /**
     * Finds modules for a particular programme,
     * year and semester.
     *
     * @param programmeCode the programme identifier
     * @param programmeYear the year of the programme
     * @param semester the semester number
     * @return list of matching module codes
     * @throws IOException if a file operation fails
     */
    List<String> findModuleCodes(
            String programmeCode,
            int programmeYear,
            int semester) throws IOException;
}