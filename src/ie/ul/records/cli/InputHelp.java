package ie.ul.records.cli;

import java.util.Scanner;
import java.util.List;

public class InputHelp {
    private static final Scanner scanner = new Scanner(System.in);

    private static final List<String> validGrades = List.of("A1", "A2", "B1", "B2", "B3", "C1", "C2", "C3", "D1", "D2", "F", "NG");

    public static String readGrade(String prompt) {
        while (true) {
            System.out.print(prompt);
            String grade = scanner.nextLine().trim().toUpperCase();
            if (validGrades.contains(grade)) {
                return grade;
            }
            System.out.println("Error! Invalid grade for University of Limerick.");
        }
    }

    public static String readString(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty() && !input.contains(",")) {
                return input;
            }
            System.out.println("Error! Input cannot be empty or have any commas.");
        }
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println("Error! Only numbers between " + min + " and " + max + " can be entered.");
            }
            catch (NumberFormatException e) {
                System.out.println("Error! Only digits can be entered.");
            }
        }
    }
}