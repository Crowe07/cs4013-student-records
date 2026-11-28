package ie.ul.records.repository;

import ie.ul.records.model.ModuleResult;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores and retrieves module results from a CSV file.
 */
public class CSVResultRepository implements ResultRepository {

    private final String filePath = "data/results.csv";

    @Override
    public boolean add(ModuleResult result) throws IOException {

        for (ModuleResult existing :
                findByRegistrationId(result.getRegistrationId())) {

            if (existing.getModuleCode()
                    .equalsIgnoreCase(result.getModuleCode())
                    && existing.getAcademicYear()
                    .equals(result.getAcademicYear())
                    && existing.getProgrammeYear()
                    == result.getProgrammeYear()
                    && existing.getSemester()
                    == result.getSemester()
                    && existing.getNumberOfAttempts()
                    == result.getNumberOfAttempts()) {

                return false;
            }
        }

        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(filePath, true))) {

            writer.newLine();

            writer.write(result.getRegistrationId() + ","
                    + result.getModuleCode() + ","
                    + result.getAcademicYear() + ","
                    + result.getProgrammeYear() + ","
                    + result.getSemester() + ","
                    + result.getGrade() + ","
                    + result.getNumberOfAttempts());

            writer.newLine();
        }

        return true;
    }

    @Override
    public List<ModuleResult> findByRegistrationId(
            String registrationId) throws IOException {

        List<ModuleResult> results = new ArrayList<>();

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(filePath))) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                if (parts[0].equalsIgnoreCase(registrationId)) {

                    ModuleResult result = new ModuleResult(
                            parts[0],
                            parts[1],
                            parts[2],
                            Integer.parseInt(parts[3]),
                            Integer.parseInt(parts[4]),
                            parts[5],
                            Integer.parseInt(parts[6])
                    );

                    results.add(result);
                }
            }
        }

        return results;
    }
}
