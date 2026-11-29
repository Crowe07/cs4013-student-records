package ie.ul.records;
import ie.ul.records.cli.CLIMenu;

public class Main {
    public static void main(String[] args) {
        System.out.println("UL Student Records System");
        CLIMenu menu = new CLIMenu();
        menu.start();
    }
}