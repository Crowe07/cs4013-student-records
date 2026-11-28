package ie.ul.records.cli;

public class CLIMenu {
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
    }
}