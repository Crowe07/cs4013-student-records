package ie.ul.records.service;

public class Transcript {
    public String generateTranscript(String studentID) {
        StringBuilder sb = new Stringbuilder();

        sb.append();
        sb.append("Student Transcript");
        sb.append();
        sb.append("Student ID: ").append(studentID).append();
        sb.append("Student Name:  \n"); 
        sb.append("Program: \n");

        return sb.toString();
    }
}