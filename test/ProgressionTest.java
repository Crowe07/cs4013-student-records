import ie.ul.records.repository.*;
import ie.ul.records.service.QcaCalculator;
import ie.ul.records.service.ProgressionService;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Tests the progression outcomes
 */

public class ProgressionTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    public static void main(String[] args) throws Exception {

    Path currentFolder = Path.of("").toAbsolutePath();

        if (!currentFolder.getFileName().toString()
                .equals("progression-test")) {
            throw new IllegalStateException(
                    "Run from progression-test");
        }

        Files.createDirectories(Path.of("data"));

        //simplified testing data, just using 2 modules 6 creds each
        Files.writeString(Path.of("data/modules.csv"),
                "moduleCode,title,credits\n"
                + "TEST101,Test Module One,6\n"
                + "TEST102,Test Module Two,6\n");

         Files.writeString(Path.of("data/programme_modules.csv"),
                "programmeCode,moduleCode,programmeYear,semester\n"
                + "LM174,TEST101,1,1\n"
                + "LM174,TEST102,1,2\n");

         Files.writeString(Path.of("data/registrations.csv"),
                "registrationId,studentId,programmeCode,academicYear,status\n"
                + "R_PASS,S001,LM174,2026/27,ACTIVE\n"
                + "R_LOW,S002,LM174,2026/27,ACTIVE\n"
                + "R_FAIL,S003,LM174,2026/27,ACTIVE\n"
                + "R_MISSING,S004,LM174,2026/27,ACTIVE\n");

        Files.writeString(Path.of("data/results.csv"),
                "registrationId,moduleCode,academicYear,programmeYear,semester,grade,numberOfAttempts\n"

             // Both B2: QCA 3.00
                + "R_PASS,TEST101,2026/27,1,1,B2,1\n"
                + "R_PASS,TEST102,2026/27,1,2,B2,1\n"

                // Both D1: QCA 1.60
                + "R_LOW,TEST101,2026/27,1,1,D1,1\n"
                + "R_LOW,TEST102,2026/27,1,2,D1,1\n"

                // One F and one A1: QCA 2.00
                + "R_FAIL,TEST101,2026/27,1,1,F,1\n"
                + "R_FAIL,TEST102,2026/27,1,2,A1,1\n"

                // Missing second module result
                + "R_MISSING,TEST101,2026/27,1,1,B2,1\n");

        RegistrationRepository registrations =
                new CSVRegistrationRepository();

        ResultRepository results =
                new CSVResultRepository();

        ModuleRepository modules =
                new CSVModuleRepository();

        ProgrammeModuleRepository programmeModules =
                new CSVProgrammeModuleRepository();

        QcaCalculator calculator =
                new QcaCalculator(modules, results);

        ProgressionService progression =
                new ProgressionService(
                        registrations,
                        results,
                        programmeModules,
                        calculator
                );

        check("Meets minimum progression standard",
                progression.assessProgression("R_PASS", "2026/27")
                        .equals("MEETS_MINIMUM_STANDARD"));

        check("Low QCA requires review",
                progression.assessProgression("R_LOW", "2026/27")
                        .equals("REQUIRES_REVIEW"));

        check("Failed required module requires review",
                progression.assessProgression("R_FAIL", "2026/27")
                        .equals("REQUIRES_REVIEW"));

        check("Missing module result gives insufficient data",
                progression.assessProgression("R_MISSING", "2026/27")
                        .equals("INSUFFICIENT_DATA"));

        check("Unknown registration gives insufficient data",
                progression.assessProgression("INVALID", "2026/27")
                        .equals("INSUFFICIENT_DATA"));

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0) {
            System.exit(1);
        }
    }
}   