import ie.ul.records.model.Module;
import ie.ul.records.model.ModuleResult;
import ie.ul.records.repository.*;

public class RepositoryTest {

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

        ModuleRepository modules =
                new CSVModuleRepository();

        ResultRepository results =
                new CSVResultRepository();

        ProgrammeModuleRepository programmes =
                new CSVProgrammeModuleRepository();

        // Module tests
        check("Retrieve all modules",
                modules.findAll().size() == 3);

        check("Find existing module",
                modules.findByCode("CS4013") != null);

        check("Find nonexistent module",
                modules.findByCode("INVALID") == null);

        Module newModule =
                new Module("TEST001", "Test Module", 6);

        check("Add new module",
                modules.add(newModule));

        check("Reject duplicate module",
                !modules.add(newModule));

        // Result tests
        check("Find student results",
                results.findByRegistrationId("R001").size() == 3);

        check("Unknown registration",
                results.findByRegistrationId("INVALID").isEmpty());

        ModuleResult result = new ModuleResult(
                "R001", "TEST001", "2026/27",
                2, 1, "A1", 1);

        check("Add new result",
                results.add(result));

        check("Reject duplicate result",
                !results.add(result));

        ModuleResult repeat = new ModuleResult(
                "R001", "TEST001", "2026/27",
                2, 1, "B1", 2);

        check("Allow repeat attempt",
                results.add(repeat));

        // Programme module tests
        check("Find programme modules",
                programmes.findModuleCodes("LM121", 2, 1)
                        .size() == 3);

        check("Unknown programme",
                programmes.findModuleCodes("INVALID", 2, 1)
                        .isEmpty());

        check("Incorrect semester",
                programmes.findModuleCodes("LM121", 2, 2)
                        .isEmpty());

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0) {
            System.exit(1);
        }
    }
}
