package ie.ul.records.repository;

import ie.ul.records.model.Module;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores and retrieves modules from a CSV file.
 */
public class CSVModuleRepository implements ModuleRepository {

    private final String filePath = "data/modules.csv";

    @Override
    public boolean add(Module module) throws IOException {

        if (findByCode(module.getModuleCode()) != null) {
            return false;
        }

        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(filePath, true))) {
                    
            writer.newLine();

            writer.write(module.getModuleCode() + ","
                    + module.getTitle() + ","
                    + module.getCredits());

            writer.newLine();
        }

        return true;
    }

    @Override
    public Module findByCode(String moduleCode) throws IOException {

        for (Module module : findAll()) {
            if (module.getModuleCode().equalsIgnoreCase(moduleCode)) {
                return module;
            }
        }

        return null;
    }

    @Override
    public List<Module> findAll() throws IOException {

        List<Module> modules = new ArrayList<>();

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(filePath))) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                modules.add(new Module(
                        parts[0],
                        parts[1],
                        Integer.parseInt(parts[2])
                ));
            }
        }

        return modules;
    }
}
