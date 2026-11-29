package ie.ul.records.model;

public class Student{

        private String StudentId;
        private String name;
    

        public Student(String StudentId, String name){
                this.StudentId = StudentId;
                this.name = name;
            }

        public String getStudentId(){
            return StudentId;
        }

        public String getName(){
            return name;
         }
     }