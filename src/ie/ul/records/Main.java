package ie.ul.records;
import ie.ul.records.service.Transcript;

import ie.ul.records.cli.CLIMenu;
import ie.ul.records.repository.CSVModuleRepository;
import ie.ul.records.repository.CSVResultRepository;
import ie.ul.records.repository.CSVStudentRepository;
import ie.ul.records.repository.ModuleRepository;
import ie.ul.records.repository.ResultRepository;
import ie.ul.records.repository.StudentRepository;
import ie.ul.records.repository.ProgrammeRepository;
import ie.ul.records.repository.CSVProgrammeRepository;
import ie.ul.records.repository.RegistrationRepository;
import ie.ul.records.repository.CSVRegistrationRepository;
import ie.ul.records.service.RegistrationService;

/**
 * Where the UL Student Records System begins.
 * Imports and initialises repositories before launching CLI Menu
 */



public class Main {
    public static void main(String[] args) {

        StudentRepository studentRepository = new CSVStudentRepository();

        ModuleRepository moduleRepository = new CSVModuleRepository();

        ResultRepository resultRepository = new CSVResultRepository();

        ProgrammeRepository programmeRepository = new CSVProgrammeRepository();

        RegistrationRepository registrationRepository = new CSVRegistrationRepository();

        Transcript transcript = new Transcript(studentRepository, moduleRepository, resultRepository);

        RegistrationService registrationService = new RegistrationService(studentRepository, programmeRepository, registrationRepository);



        //System.out.println("UL Student Records System");
        CLIMenu menu = new CLIMenu(studentRepository, moduleRepository, resultRepository, programmeRepository, registrationService, transcript);
        
        menu.start();
    }
}