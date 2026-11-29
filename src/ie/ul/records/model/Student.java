package ie.ul.records.model;

/**
 * represents a student in records system
 */
public class Student{

        private String studentId;
        private String name;
    

        public Student(String studentId, String name){
                this.studentId = studentId;
                this.name = name;
            }

        public String getStudentId(){
            return studentId;
        }

        public String getName(){
            return name;
         }
     }