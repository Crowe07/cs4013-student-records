package ie.ul.records.cli;

public class CLIMenu {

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
                // when transcript is done, add here!!!
            }
            else {
                String registrationID = InputHelp.readString("Enter Registration ID: ");
                System.out.println("Displaying QCA for " + registrationID);
            }
        }
    }
}