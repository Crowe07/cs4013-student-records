package ie.ul.records.model;

/**
 * represents a student's registration on a programme
 */

public class Registration{

    private String registrationId;
    private String studentId;
    private String programmeCode;
    private String academicYear;
    private String status;

    public Registration(String registrationId, 
    String studentId, String programmeCode,
    String academicYear, String status){
        this.registrationId = registrationId;
        this.studentId = studentId;
        this.programmeCode = programmeCode;
        this.academicYear = academicYear;
        this.status = status;
    }

    public String getRegistrationId(){
        return registrationId;

    }

    public String getStudentId(){
        return studentId;
    }

    public String getProgrammeCode(){
        return programmeCode;
    }

    public String getAcademicYear(){
        return academicYear;
    }

    public String getStatus(){
        return status;
    }
}