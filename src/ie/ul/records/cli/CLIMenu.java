package ie.ul.records.cli;
import ie.ul.records.service.Transcript;
import ie.ul.records.service.RegistrationService;
import java.io.IOException;
import java.util.List;

import ie.ul.records.model.Module;
import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.Student;
import ie.ul.records.model.Programme;
import ie.ul.records.model.Registration;

import ie.ul.records.repository.ModuleRepository;
import ie.ul.records.repository.ResultRepository;
import ie.ul.records.repository.StudentRepository;
import ie.ul.records.repository.ProgrammeRepository;

import ie.ul.records.service.QcaCalculator;
import ie.ul.records.service.ProgressionService;

/**
 * CLIMenu provides menus for students, faculty and the exam board.
 */

public class CLIMenu {

    /**
     * Constructs CLIMenu with the repositories and services required.
     * @param studentRepository manages student records
     * @param moduleRepository manages module records
     * @param resultRepository manages module results
     * @param transcript generates student transcripts
     */
    private final StudentRepository studentRepository;
    private final ModuleRepository moduleRepository;
    private final ResultRepository resultRepository;

    private final ProgrammeRepository programmeRepository;
    private final RegistrationService registrationService;

    private final QcaCalculator qcaCalculator;
    private final ProgressionService progressionService;

    private final Transcript transcript;



    public CLIMenu(StudentRepository studentRepository, ModuleRepository moduleRepository, ResultRepository resultRepository, ProgrammeRepository programmeRepository, RegistrationService registrationService, QcaCalculator qcaCalculator, ProgressionService progressionService, Transcript transcript) {
        this.studentRepository = studentRepository;
        this.moduleRepository = moduleRepository;
        this.resultRepository = resultRepository;
        this.programmeRepository = programmeRepository;
        this.registrationService = registrationService;
        this.qcaCalculator = qcaCalculator;
        this.progressionService = progressionService;
        this.transcript = transcript;
    }

    /**
     * Starting the main interactive menu loop for selecting what the user wants to see
     */
    public void start() {
        boolean running = true;

        System.out.println("UL STUDENT RECORDS");
        System.out.println();

        while (running) {
            System.out.println("\nSelect Menu");
            System.out.println("0: Exit");
            System.out.println("1: Student Portal");
            System.out.println("2: Faculty Portal");
            System.out.println("3: Exam Portal");


            int choice = InputHelp.readInt("Enter your choice (number): ", 0, 3);

            if (choice == 0) {
                System.out.println("Exiting program.");
                running = false;
            }
            else if (choice == 1) {
                studentMenu();
            }
            else if (choice == 2) {
                facultyMenu();
            }
            else {
                examMenu();
            }
        }
    }

    private void studentMenu() {
        boolean done = false;
        while (!done) {
            System.out.println();
            System.out.println("Student Portal");
            System.out.println();
            System.out.println("0: Return to Menu");
            System.out.println("1: View Transcript");
            System.out.println("2: View QCA");

            int choice = InputHelp.readInt("Enter your choice: ", 0, 2);

            if (choice == 0) {
                done = true;
            }
            else if (choice == 1) {
                String studentID = InputHelp.readString("Please enter your Student ID: ");

                String registrationID = InputHelp.readString("Please enter your registration ID: ");

                System.out.println("Showing transcript for " + studentID);

                System.out.println(transcript.generateTranscript(studentID, registrationID));
            }
            else {
                String registrationID = InputHelp.readString("Enter Registration ID: ");

            String academicYear =
                InputHelp.readString("Enter academic year: ");

            int semester =
                InputHelp.readInt("Enter semester (1 or 2): ", 1, 2);   

            try {
                Double semesterQca = qcaCalculator.calculateSemesterQca(
                        registrationID, academicYear, semester);

                Double overallQca =
                        qcaCalculator.calculateOverallQca(registrationID);

                System.out.println("Semester QCA: "
                        + (semesterQca == null ? "Unavailable"
                        : String.format("%.2f", semesterQca)));

                System.out.println("Overall QCA: "
                        + (overallQca == null ? "Unavailable"
                        : String.format("%.2f", overallQca)));

            } catch (IOException e) {
                System.out.println("Error calculating QCA: " + e.getMessage()); 
            }
        }
    }
}

    private void facultyMenu() {
        boolean done = false;

        while (!done) {
            System.out.println();
            System.out.println("Faculty Portal");
            System.out.println();
            System.out.println("0: Return to Menu");
            System.out.println("1: Record Module Result");
            System.out.println("2: Search for Student Transcript");

            int choice = InputHelp.readInt("Enter your choice: ", 0, 2);

            if (choice == 0) {
                done = true;
            }
            else if (choice == 1) {
                String registrationID = InputHelp.readString("Enter Registration ID: ");

                String moduleCode = InputHelp.readString("Enter the module code: ");

                String year = InputHelp.readString("Enter the academic year: ");

                int programYear = InputHelp.readInt("Enter the year of the program: ", 1, 6);

                int semester = InputHelp.readInt("Enter (1) for semester 1 or (2) for semester 2: ", 1, 2);

                String grade = InputHelp.readGrade("Enter the grade: ");

                int attemptAmount = InputHelp.readInt("Enter the number of attempts for this module (1-4): ", 1, 4);

                try {
                    ModuleResult result = new ModuleResult(registrationID, moduleCode, year, programYear, semester, grade, attemptAmount);
                    boolean added = resultRepository.add(result);

                    if (added) {
                        System.out.println("The grade recorded is: " + grade + " for " + moduleCode + ", (number of attempts): " + attemptAmount + ".");
                    }
                    else {
                        System.out.println("Error! This module result exists already.");
                    }
                }
                catch (IOException e) {
                    System.out.println("Error saving result to CSV: " + e.getMessage());
                }
            }
            else {
                String studentID = InputHelp.readString("Please enter Student ID: ");

                String registrationID = InputHelp.readString("Please enter registration ID: ");

                System.out.println("This is the transcript for " + studentID);
                
                System.out.println(transcript.generateTranscript(studentID, registrationID));
            }
        }
    }
    

    private void examMenu() {
        boolean done = false;
        while (!done) {
            System.out.println();
            System.out.println("Exam Portal");
            System.out.println();
            System.out.println("0: Return to Menu");
            System.out.println("1: Add Student");
            System.out.println("2: Add Program");
            System.out.println("3: Add Module");
            System.out.println("4: Register Student on Program");
            System.out.println("5: Review Progress");

            int choice = InputHelp.readInt("Enter your choice: ", 0, 5);

            if (choice == 0) {
                done = true;
            }
            else if (choice == 1) {
                String studentID = InputHelp.readString("Enter Student ID: ");
                String name = InputHelp.readString("Enter the name of the student: ");
                try {
                    boolean added = studentRepository.add(new Student(studentID, name));
                    if (added) {
                        System.out.println("Added student: " + name + " with the student ID: " + studentID);
                    }
                    else {
                        System.out.println("Error! Student with that ID already exists.");
                    }
                }
                catch (IOException e) {
                    System.out.println("There was an error saving student to CSV: " + e.getMessage());
                }  

            }
            else if (choice == 2) {
                String programCode = InputHelp.readString("Enter the program code: ");
                String title = InputHelp.readString("Enter the name of the program: ");
                String level = InputHelp.readString("Enter (UG) for undergraduate or (PG) for postgraduate: ");

                int duration = InputHelp.readInt("Enter the duration of the program in years: ", 1, 6);
                String type = InputHelp.readString("Enter the type of program (research / taught): ");
                String department = InputHelp.readString("Enter the department it is a part of: ");

                try {
                    Programme programme = new Programme(programCode, title, level, duration, type, department);
                    
                    boolean added = programmeRepository.add(programme);
                    if (added) {
                        System.out.println("Added the program: " + programCode + " - " + title);
                    }
                    else{
                        System.out.println("Error! Programme code already exists.");
                    }
                }
                catch (IOException e) {
                    System.out.println("Error saving programme to CSV: " + e.getMessage());
                }
            

            }
            else if (choice == 3) {
                String moduleCode = InputHelp.readString("Enter the module code: ");
                String title = InputHelp.readString("Enter the title of the module: ");
                int credits = InputHelp.readInt("Enter the number of credits (1 - 60): ", 1, 60);
                try {
                    boolean added = moduleRepository.add(new Module(moduleCode, title, credits));
                    if (added) {
                        System.out.println("Added the module: " + moduleCode + " - " + title);
                    }
                    else {
                        System.out.println("Error! This module code already exists.");
                    }
                } 
                catch (IOException e) {
                    System.out.println("There was an error saving the module to CSV: " + e.getMessage());
                }
            }
            else if (choice == 4) {
                
                String studentID = InputHelp.readString("Enter the student's ID: ");
                String programCode = InputHelp.readString("Enter the program code: ");
                String year = InputHelp.readString("Enter the academic year: ");
                
                try {
                    Registration registration = registrationService.registerStudent(studentID, programCode, year);

                    if (registration != null) {
                        System.out.println("Student " + studentID + " successfully registered on " + programCode);
                        System.out.println("Registration ID: " + registration.getRegistrationId());
                    }
            
            else {
               System.out.println("Registration unsuccessful. Check that the student and programme exist and are not already linked.");
            }
        }
        catch (IOException e) {
            System.out.println("Error saving registration: " + e.getMessage());
        }
    }
    else {
        String year = InputHelp.readString("Enter the academic year to review (e.g 2021): ");

        String registrationID = InputHelp.readString("Enter the Registration ID: ");

        try {
                String status = progressionService.assessProgression(
                        registrationID, year);

                System.out.println("Progression assessment: " + status);

            } catch (IOException e) {
                System.out.println("Error assessing progression: "
                        + e.getMessage());
            }
        }    
     }
  }
 }




