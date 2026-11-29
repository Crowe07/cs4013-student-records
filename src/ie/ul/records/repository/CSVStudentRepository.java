package ie.ul.records.repository;

import ie.ul.records.model.Student;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores and gets students from a CSV file
 */

public class CSVStudentRepository implements StudentRepository {

    private static final String FILE_PATH = "data/students.csv";

    @Override
    public boolean add(Student student) throws IOException {

        if (findById(student.getStudentId()) != null) {
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter(FILE_PATH, true))) {

            writer.write(student.getStudentId() + "," + student.getName());
            writer.newLine();   
        } 
        
        return true;
}

    @Override 
    public Student findById(String studentId) throws IOException {

        try (BufferedReader reader = new BufferedReader(
            new FileReader(FILE_PATH))) {

        reader.readLine();

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            if (data.length < 2) {
                continue;
            }
            
            if (data[0].equals(studentId)) {
                return new Student(data[0], data[1]);
            }
        }
    }
    return null;
}

    @Override 
    public List<Student> findAll() throws IOException {

        List<Student> students = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
            new FileReader(FILE_PATH))) {

       reader.readLine();

         String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            if (data.length < 2) {
                continue;
            }

            Student student = new Student(data[0], data[1]);

            students.add(student);
         }
     }
       return students;
   }
}

