import ie.ul.records.model.Student;
import ie.ul.records.model.Programme;
import ie.ul.records.model.Registration;
import ie.ul.records.repository.*;
import ie.ul.records.service.RegistrationService;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Tests student, programme and registration 
 */

public class RegistrationTest {

    private static int passed = 0;
    private static int failed = 0;

     private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    public static void main(String[] args) throws Exception {

        Path currentFolder = Path.of("").toAbsolutePath();

        if(!currentFolder.getFileName().toString().equals("registration-test")) {
            throw new IllegalStateException("Run test from registraion-test");

        }

        Files.createDirectories(Path.of("data"));

        Files.writeString(Path.of("data/students.csv"),
                "studentId,name\n");

        Files.writeString(Path.of("data/programmes.csv"),
                "programmeCode,title,level,durationYears,type,department\n");

        Files.writeString(Path.of("data/registrations.csv"),
                "registrationId,studentId,programmeCode,academicYear,status\n");

        StudentRepository students = new CSVStudentRepository();
        ProgrammeRepository programmes = new CSVProgrammeRepository();
        RegistrationRepository registrations =
                new CSVRegistrationRepository();

        RegistrationService service = new RegistrationService(
                students, programmes, registrations);

        //model tests

        Student student = new Student("12345678", "Jane Smith");

        check("Student ID getter",
                student.getStudentId().equals("12345678"));

        check("Student name getter",
                student.getName().equals("Jane Smith"));

        Programme programme = new Programme(
                "LM121", "Computer Science",
                "Undergraduate", 4, "Taught", "Computer Science");

        check("Programme code getter",
                programme.getProgrammeCode().equals("LM121"));

        check("Programme duration getter",
                programme.getDurationYears() == 4);

        Registration registration = new Registration(
                "REG001", "12345678", "LM121", "2026/27", "ACTIVE");

        check("Registration ID getter",
                registration.getRegistrationId().equals("REG001"));

        check("Registration status getter",
                registration.getStatus().equals("ACTIVE"));

        //student repo tests

        check("Add student",
                students.add(student));

        check("Reject duplicate student",
                !students.add(student));

        check("Find existing student",
                students.findById("12345678") != null);

        check("Find nonexistent student",
                students.findById("INVALID") == null);

        check("Retrieve all students",
                students.findAll().size() == 1);
        
        //programme repo tests

        check("Add programme",
                programmes.add(programme));

        check("Reject duplicate programme",
                !programmes.add(programme));

        check("Find existing programme",
                programmes.findByCode("LM121") != null);

        check("Find programme ignoring case",
                programmes.findByCode("lm121") != null);

        check("Find nonexistent programme",
                programmes.findByCode("INVALID") == null);

        check("Retrieve all programmes",
                programmes.findAll().size() == 1);

        //registraion repo tests

        check("Add registration",
                registrations.add(registration));

        check("Reject duplicate registration ID",
                !registrations.add(registration));

        check("Find registration by ID",
                registrations.findById("REG001") != null);

        check("Find nonexistent registration",
                registrations.findById("INVALID") == null);

        check("Find registrations by student ID",
                registrations.findByStudentId("12345678").size() == 1);

        check("Unknown student registrations",
                registrations.findByStudentId("INVALID").isEmpty());

        check("Retrieve all registrations",
                registrations.findAll().size() == 1);

        //registration service tests

        check("Reject nonexistent student",
                service.registerStudent(
                        "INVALID", "LM121", "2026/27") == null);

        check("Reject nonexistent programme",
                service.registerStudent(
                        "12345678", "INVALID", "2026/27") == null);

        check("Reject student already on programme",
                service.registerStudent(
                        "12345678", "LM121", "2026/27") == null);

        //add another programme for a successful registration

        Programme secondProgramme = new Programme(
                "LM051", "Business Studies",
                "Undergraduate", 4, "Taught", "Business");

        programmes.add(secondProgramme);

        Registration newRegistration = service.registerStudent(
                "12345678", "LM051", "2026/27");

        check("Register student successfully",
                newRegistration != null);

        check("Generated registration ID exists",
                newRegistration != null
                        && newRegistration.getRegistrationId() != null
                        && !newRegistration.getRegistrationId().isEmpty());

        check("New registration has ACTIVE status",
                newRegistration != null
                        && newRegistration.getStatus().equals("ACTIVE"));

        check("Registration saved to CSV",
                newRegistration != null
                        && registrations.findById(
                                newRegistration.getRegistrationId()) != null);

        check("Student now has two registrations",
                registrations.findByStudentId("12345678").size() == 2);

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0) {
            System.exit(1);
        }
    }
}

        

