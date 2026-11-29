package ie.ul.records.repository;

import java.io.IOException;
import java.util.List;

public interface ProgrammeModuleRepository {

    List<String> findModuleCodes(
        String programmeCode,
        int programmeYear,
        int semester
    ) throws IOException;
}