package ie.ul.records.repository;

import ie.ul.records.model.Programme;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores and gets programmes from a CSV file.
 */
public class CSVProgrammeRepository implements ProgrammeRepository {

    private static final String FILE_PATH = "data/programmes.csv";



@Override
public boolean add(Programme programme) throws IOException {

    if (findByCode(programme.getProgrammeCode()) != null) {
        return false;
    }

    try (BufferedWriter writer = new BufferedWriter(
            new FileWriter(FILE_PATH, true))) {

        writer.write(programme.getProgrammeCode() + ","
                + programme.getTitle() + ","
                + programme.getLevel() + ","
                + programme.getDurationYears() + ","
                + programme.getType() + ","
                + programme.getDepartment());

        writer.newLine();
    }

    return true;
}

@Override
    public Programme findByCode(String programmeCode) throws IOException {

        for (Programme programme : findAll()) {

            if (programme.getProgrammeCode().equalsIgnoreCase(programmeCode)) {
                return programme;
            }
        }

        return null;
    }


 @Override
    public List<Programme> findAll() throws IOException {

        List<Programme> programmes = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(FILE_PATH))) {

            reader.readLine(); // Skip CSV header

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 6) {
                    continue;
                }

                Programme programme = new Programme(
                        data[0],
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        data[4],
                        data[5]
                );

                programmes.add(programme);
            }
        }

        return programmes;
    }
}

