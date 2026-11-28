package ie.ul.records.repository;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Retrieves modules assigned to a programme
 * for a specific year and semester.
 */
public class CSVProgrammeModuleRepository
        implements ProgrammeModuleRepository {

    private final String filePath =
            "data/programme_modules.csv";

    @Override
    public List<String> findModuleCodes(
            String programmeCode,
            int programmeYear,
            int semester) throws IOException {

        List<String> moduleCodes = new ArrayList<>();

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(filePath))) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                if (parts[0].equalsIgnoreCase(programmeCode)
                        && Integer.parseInt(parts[2]) == programmeYear
                        && Integer.parseInt(parts[3]) == semester) {

                    moduleCodes.add(parts[1]);
                }
            }
        }

        return moduleCodes;
    }
}
