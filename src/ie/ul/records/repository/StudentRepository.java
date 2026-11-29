package ie.ul.records.repository;

import ie.ul.records.model.Student;
import java.io.IOException;
import java.util.List;

//**
// Defines operations for storing and getting students
//  */
public interface StudentRepository {

    boolean add(Student student) throws IOException;

    Student findById(String studentId) throws IOException;

    List<Student> findAll() throws IOException;
}