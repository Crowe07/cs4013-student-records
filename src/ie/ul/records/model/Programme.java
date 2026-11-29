package ie.ul.records.model;

/**
 * Represents a university programme
 */

public class Programme{

    private String programmeCode;
    private String title;
    private String level;
    private int durationYears;
    private String type;
    private String department;

    public Programme(String programmeCode,
    String title, String level,
    int durationYears, String type, String department){
        this.programmeCode = programmeCode;
        this.title = title;
        this.level = level;
        this.durationYears = durationYears;
        this.type = type;
        this.department = department;
    }

    public String getProgrammeCode(){
        return programmeCode;
    }

    public String getTitle(){
        return title;
    }

    public String getLevel(){
        return level;
    }

    public int getDurationYears(){
        return durationYears;
    }

    public String getType(){
        return type;
    }

    public String getDepartment(){
        return department;
    }

    
}