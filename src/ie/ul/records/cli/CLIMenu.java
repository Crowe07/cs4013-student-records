package ie.ul.records.cli;
import ie.ul.records.service.Transcript;

public class CLIMenu {
    private final Transcript transcript = new Transcript();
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
                System.out.println("Showing transcript for " + studentID);
                String transcript = transcript.generateTranscript(studentID);
                System.out.println(transcript);
            }
            else {
                String registrationID = InputHelp.readString("Enter Registration ID: ");
                System.out.println("Displaying QCA for " + registrationID);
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

                System.out.println("The grade recorded is: " + grade + " for " + moduleCode + ", (number of attempts): " + attemptAmount + ".");
                // add results when done
            }
            else {
                String studentID = InputHelp.readString("Enter Student ID: ");
                System.out.println("This is the transcript for " + studentID);
                String transcript = transcript.generateTranscript(studentID);
                System.out.println(transcript);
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
                System.out.println("Added student: " + name + " with the student ID: " + studentID);
                // add student when done
            }
            else if (choice == 2) {
                String programCode = InputHelp.readString("Enter the program code: ");
                String title = InputHelp.readString("Enter the name of the program: ");
                String level = InputHelp.readString("Enter (UG) for undergraduate or (PG) for postgraduate: ");

                int duration = InputHelp.readInt("Enter the duration of the program in years: ", 1, 6);
                String type = InputHelp.readString("Enter the type of program (research / taught): ");
                String department = InputHelp.readString("Enter the department it is a part of: ");
                System.out.println("Added the program: " + programCode + " - " + title);
                // include program here
            }
            else if (choice == 3) {
                String moduleCode = InputHelp.readString("Enter the module code: ");
                String title = InputHelp.readString("Enter the title of the module: ");
                int credits = InputHelp.readInt("Enter the number of credits (1 - 60): ", 1, 60);
                System.out.println("Added the module: " + moduleCode + " - " + title);
                // module here
            }
            else if (choice == 4) {
                String registrationID = InputHelp.readString("Enter Registration ID: ");
                String studentID = InputHelp.readString("Enter the student's ID: ");
                String programCode = InputHelp.readString("Enter the program code: ");
                String year = InputHelp.readString("Enter the academic year: ");
                System.out.println("The student " + studentID + " had been registered on " + programCode + " (" + registrationID + ")");
                // add reg here
            }
            else {
                String year = InputHelp.readString("Enter the academic year to review (e.g. 2020): ");
                String registrationID = InputHelp.readString("Enter the Registration ID: ");
                System.out.println("Checking the progression for " + registrationID + " for the academic year " + year);
                // add progress when done here
            }
        }
    }
}