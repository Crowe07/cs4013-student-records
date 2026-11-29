package ie.ul.records.service;
import java.io.IOException;
import java.util.List;

import ie.ul.records.model.Module;
import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.Student;
import ie.ul.records.repository.ModuleRepository;
import ie.ul.records.repository.ResultRepository;
import ie.ul.records.repository.StudentRepository;

/**
 * Assembles and formats a student's transcript
 * Uses stored student, module and result records.
 */

public class Transcript {
    private final StudentRepository studentRepository;
    private final ModuleRepository moduleRepository;
    private final ResultRepository resultRepository;

    /**
     * Constructs transcript service with the data from the below repositories:
     * @param studentRepository used to get student details (name, student ID, etc.)
     * @param moduleRepository retrieves module titles and credits
     * @param resultRepository gets results of modules
     */

    public Transcript(StudentRepository studentRepository, ModuleRepository moduleRepository, ResultRepository resultRepository) {
        this.studentRepository = studentRepository;
        this.moduleRepository = moduleRepository;
        this.resultRepository = resultRepository;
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

            sb.append("Student Transcript\n");
            sb.append("Student ID: ").append(studentID).append("\n");
            sb.append("Student Name: ").append(student.getName()).append("\n"); 
            sb.append("Registration: ").append(registrationID).append("\n");

            List<ModuleResult> results = resultRepository.findByRegistrationId(registrationID);
            if (results.isEmpty()) {
                sb.append("No recorded module results.");
            }
            else {
                for (ModuleResult res : results) {
                    Module mod = moduleRepository.findByCode(res.getModuleCode());
                    String title = (mod != null) ? mod.getTitle() : "Unknown Module.";
                    int credits = (mod != null) ? mod.getCredits() : 0;

                     sb.append("Academic Year: " + res.getAcademicYear() + " - Semester: " + res.getSemester() + "\n");
                     sb.append(res.getModuleCode() + " - " + title + " | Credits: " + credits + " | Grade: " + res.getGrade() + " | Attempt(s): " + res.getNumberOfAttempts() + "\n");
                }
            }

            sb.append("\n");
            sb.append("Semester QCA: 3.7\n");
            sb.append("Overall QCA: 3.7\n");
            sb.append("Progress Status: PROCEED");
            sb.append("\n");

        } catch (IOException e) {
            return "Error reading records from CSV file: " + e.getMessage();
        }
        return sb.toString();  
    }
}