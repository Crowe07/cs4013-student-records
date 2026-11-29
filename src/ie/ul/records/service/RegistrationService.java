package ie.ul.records.service;

import ie.ul.records.model.Registration;
import ie.ul.records.repository.StudentRepository;
import ie.ul.records.repository.ProgrammeRepository;
import ie.ul.records.repository.RegistrationRepository;

import java.io.IOException;
import java.util.UUID;

/**
 * Handles student registration onto programmes
 */

public class RegistrationService {

    private final StudentRepository studentRepo;
    private final ProgrammeRepository programmeRepo;
    private final RegistrationRepository registrationRepo;

    public RegistrationService(
            StudentRepository studentRepo,
            ProgrammeRepository programmeRepo,
            RegistrationRepository registrationRepo) {

        this.studentRepo = studentRepo;
        this.programmeRepo = programmeRepo;
        this.registrationRepo = registrationRepo;
    }

    public Registration registerStudent(
            String studentId,
            String programmeCode,
            String academicYear) throws IOException {

                if (studentRepo.findById(studentId) == null) {
                    return null;
                }

                if (programmeRepo.findByCode(programmeCode) == null) {
                    return null;
                }

                for (Registration registration : registrationRepo.findByStudentId(studentId)) {

                    if (registration.getProgrammeCode().equalsIgnoreCase(programmeCode)) {
                        return null;
                    }
                }
                String registrationId = UUID.randomUUID().toString();

                Registration registration = new Registration(
                        registrationId,
                        studentId,
                        programmeCode,
                        academicYear,
                        "ACTIVE"
                );

                if (registrationRepo.add(registration)) {
                    return registration;
                }

                return null;
            }
}