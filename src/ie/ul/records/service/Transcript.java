package ie.ul.records.service;

public class Transcript {
    public String generateTranscript(String studentID) {
        StringBuilder sb = new StringBuilder();

        sb.append("Student Transcript\n");
        sb.append("Student ID: ").append(studentID).append("\n");
        sb.append("Student Name:  \n"); 
        sb.append("Program: \n");

        sb.append("Academic Year: 2026/2027 - Semester 1\n");

        sb.append("CS4013 - Object Oriented Development | Credits: 6 | Grade: B1 | Attempt(s): 1\n");
        sb.append("MA4402 - Computer Maths 2 | Credits: 6 | Grade: C1 | Attempt(s): 1\n");
        sb.append("CS4096 - Artifiicial Intelligence For Games | Credits: 6 | Grade: A2 | Attempt(s): 1\n");
        sb.append("\n");

        sb.append("Semester QCA: 3.7\n");
        sb.append("Overall QCA: 3.7\n");
        sb.append("Progress Status: PROCEED");
        sb.append("\n");

        return sb.toString();
    }
}