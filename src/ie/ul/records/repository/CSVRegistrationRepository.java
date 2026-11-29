package ie.ul.records.repository;

import ie.ul.records.model.Registration;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores and gets registrations from a CSV file.
 */

public class CSVRegistrationRepository implements RegistrationRepository {

    private static final String FILE_PATH = "data/registrations.csv";



@Override
    public boolean add(Registration registration) throws IOException {

        if (findById(registration.getRegistrationId()) != null) {
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_PATH, true))) {

            writer.write(registration.getRegistrationId() + ","
                    + registration.getStudentId() + ","
                    + registration.getProgrammeCode() + ","
                    + registration.getAcademicYear() + ","
                    + registration.getStatus());

            writer.newLine();
        }

        return true;
    }


     @Override
    public Registration findById(String registrationId) throws IOException {

        for (Registration registration : findAll()) {

            if (registration.getRegistrationId().equals(registrationId)) {
                return registration;
            }
        }

        return null;
    }

    @Override
    public List<Registration> findByStudentId(String studentId)
            throws IOException {

        List<Registration> registrations = new ArrayList<>();

        for (Registration registration : findAll()) {

            if (registration.getStudentId().equals(studentId)) {
                registrations.add(registration);
            }
        }

        return registrations;
    }

     @Override
    public List<Registration> findAll() throws IOException {

        List<Registration> registrations = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(FILE_PATH))) {

            reader.readLine(); 

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 5) {
                    continue;
                }

                Registration registration = new Registration(
                        data[0],
                        data[1],
                        data[2],
                        data[3],
                        data[4]
                );

                registrations.add(registration);
            }
        }

        return registrations;
    }
}

