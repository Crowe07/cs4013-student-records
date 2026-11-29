package ie.ul.records.model;

/**
 * Represents a student's result in a module.
 */
public class ModuleResult {

    private String registrationId;
    private String moduleCode;
    private String academicYear;
    private int programmeYear;
    private int semester;
    private String grade;
    private int numberOfAttempts;

    public ModuleResult(String registrationId,
                        String moduleCode,
                        String academicYear,
                        int programmeYear,
                        int semester,
                        String grade,
                        int numberOfAttempts) {

        this.registrationId = registrationId;
        this.moduleCode = moduleCode;
        this.academicYear = academicYear;
        this.programmeYear = programmeYear;
        this.semester = semester;
        this.grade = grade;
        this.numberOfAttempts = numberOfAttempts;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public int getProgrammeYear() {
        return programmeYear;
    }

    public int getSemester() {
        return semester;
    }

    public String getGrade() {
        return grade;
    }

    public int getNumberOfAttempts() {
        return numberOfAttempts;
    }
}