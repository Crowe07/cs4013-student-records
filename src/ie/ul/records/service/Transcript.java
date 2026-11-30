package ie.ul.records.service;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import ie.ul.records.model.Module;
import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.Student;
import ie.ul.records.model.Registration;

import ie.ul.records.repository.ModuleRepository;
import ie.ul.records.repository.ResultRepository;
import ie.ul.records.repository.StudentRepository;
import ie.ul.records.repository.RegistrationRepository;

/**
 * Assembles and formats a student's transcript
 * Uses stored student, module and result records.
 */

public class Transcript {
    private final StudentRepository studentRepository;
    private final ModuleRepository moduleRepository;
    private final ResultRepository resultRepository;
    private final RegistrationRepository registrationRepository;
    private final QcaCalculator qcaCalculator;
    private final ProgressionService progressionService;

    /**
     * Constructs transcript service with the data from the below repositories:
     * @param studentRepository used to get student details (name, student ID, etc.)
     * @param moduleRepository retrieves module titles and credits
     * @param resultRepository gets results of modules
     */

    public Transcript(StudentRepository studentRepository, ModuleRepository moduleRepository, ResultRepository resultRepository, RegistrationRepository registrationRepository, QcaCalculator qcaCalculator, ProgressionService progressionService) {
        this.studentRepository = studentRepository;
        this.moduleRepository = moduleRepository;
        this.resultRepository = resultRepository;
        this.registrationRepository = registrationRepository;
        this.qcaCalculator = qcaCalculator;
        this.progressionService = progressionService;
    }

    /**
     * Generates a formatted transcript for a student 
     * @param studentID each student has a unique ID
     * @param registrationID the registration ID links the student to a program.
     * @return string containing the student's transcript / error 
     */

    public String generateTranscript(String studentID, String registrationID) {
        StringBuilder sb = new StringBuilder();

        try {
            Student student = studentRepository.findById(studentID);
            if (student == null) {
                return "Error! No student found with the ID " + studentID;
            }

            Registration registration = registrationRepository.findById(registrationID);

            if (registration == null ||
                    !registration.getStudentId().equals(studentID)) {
                return "Error! Registration does not belong to this student.";
            }

            sb.append("Student Transcript\n");
            sb.append("Student ID: ").append(studentID).append("\n");
            sb.append("Student Name: ").append(student.getName()).append("\n"); 
            sb.append("Registration: ").append(registrationID).append("\n");
            sb.append("Programme: ").append(registration.getProgrammeCode()).append("\n");

            List<ModuleResult> results = resultRepository.findByRegistrationId(registrationID);

            if (results.isEmpty()) {
                sb.append("No recorded module results.");
                return sb.toString();
            }

            //keeps track of academic years with recorded results
            Set<String> academicYears = new TreeSet<>();

            for (ModuleResult res : results) {
                academicYears.add(res.getAcademicYear());

                Module mod = moduleRepository.findByCode(
                        res.getModuleCode());

                String title = (mod != null)
                        ? mod.getTitle() : "Unknown Module";

                int credits = (mod != null)
                        ? mod.getCredits() : 0;

                sb.append("Academic Year: ")
                        .append(res.getAcademicYear())
                        .append(" - Semester: ")
                        .append(res.getSemester())
                        .append("\n");

                sb.append(res.getModuleCode())
                        .append(" - ").append(title)
                        .append(" | Credits: ").append(credits)
                        .append(" | Grade: ").append(res.getGrade())
                        .append(" | Attempt(s): ")
                        .append(res.getNumberOfAttempts())
                        .append("\n");
                }  

                //calc semester qca for each year
                sb.append("\nSemester QCA:\n");

                for (String year : academicYears) {

                    for (int semester = 1; semester <= 2; semester++) {

                    Double semesterQca =
                            qcaCalculator.calculateSemesterQca(registrationID, year, semester);

                    sb.append(year)
                            .append(" Semester ")
                            .append(semester)
                            .append(": ")
                            .append(formatQca(semesterQca))
                            .append("\n");
                    }
                }

                Double overallQca = qcaCalculator.calculateOverallQca(registrationID);  

                sb.append("Overall QCA: ")
                        .append(formatQca(overallQca))
                        .append("\n");

                String latestYear = academicYears.stream().reduce((first, second) -> second).orElse(null);

                String status = progressionService.assessProgression(
                    registrationID, latestYear);

            sb.append("Progress Status (")
                    .append(latestYear)
                    .append("): ")
                    .append(status)
                    .append("\n");

        } catch (IOException e) {
            return "Error reading records from CSV file: "
                    + e.getMessage();
        }

        return sb.toString();
    }

    private String formatQca(Double qca) {
        return qca == null
                ? "Unavailable"
                : String.format(java.util.Locale.ROOT, "%.2f", qca);
    }
}

                    
            
