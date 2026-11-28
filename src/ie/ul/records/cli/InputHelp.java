package ie.ul.records.cli;

import java.util.Scanner;

public class InputHelp {
    private static final Scanner scanner = new Scanner(System.in);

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
}