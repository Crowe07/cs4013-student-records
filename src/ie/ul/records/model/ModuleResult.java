package ie.ul.records.model;

public class ModuleResult {

    private String registrationId;
    private String moduleCode;
    private String grade;

    public ModuleResult(String registrationId,
                        String moduleCode, String grade) {
        this.registrationId = registrationId;
        this.moduleCode = moduleCode;
        this.grade = grade;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public String getGrade() {
        return grade;
    }
}