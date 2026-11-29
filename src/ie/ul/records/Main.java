package ie.ul.records;
import ie.ul.records.service.Transcript;

import ie.ul.records.cli.CLIMenu;
import ie.ul.records.repository.CSVModuleRepository;
import ie.ul.records.repository.CSVResultRepository;
import ie.ul.records.repository.CSVStudentRepository;
import ie.ul.records.repository.ModuleRepository;
import ie.ul.records.repository.ResultRepository;
import ie.ul.records.repository.StudentRepository;

/**
 * Where the UL Student Records System begins.
 * Imports and initialises repositories before launching CLI Menu
 */

public class Main {
    public static void main(String[] args) {
        StudentRepository studentRepository = new CSVStudentRepository();
        ModuleRepository moduleRepository = new CSVModuleRepository();
        ResultRepository resultRepository = new CSVResultRepository();
        Transcript transcript = new Transcript(studentRepository, moduleRepository, resultRepository);

        //System.out.println("UL Student Records System");
        CLIMenu menu = new CLIMenu(studentRepository, moduleRepository, resultRepository, transcript);
        menu.start();
    }
}