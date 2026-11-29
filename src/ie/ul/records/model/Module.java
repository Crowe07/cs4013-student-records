package ie.ul.records.model;

public class Module {

    private String moduleCode;
    private String title;
    private int credits;

    public Module(String moduleCode, String title, int credits) {
        this.moduleCode = moduleCode;
        this.title = title;
        this.credits = credits;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }
}