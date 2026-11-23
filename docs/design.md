design template
------------------------------------
these are just deciding on what names we use for the instance fields:

**Models:**
    
Student: studentId, name

Programme: programmeCode, title, level, duration, type, department

Module: moduleCode, title, credits

Registration: registrationId, studentId, programmeCode, academicYear, status

ModuleResult: registrationId, moduleCode, academicYear, programmeYear, semester, grade, attemptNumber
------------------------------------------------


**Services**

use the models to do operations

Registration Service: use students, programme and registration records

QcaCalc: use module result and module creds

Transcript Service: Use student, programme, result and qca info

Progression service: use student results, qca and programme reqs

**Repos**

studentRepo-save and retrieve students
programmeRepo-save and retrieve programmes
moduleRepo-save and retrieve modules
registrationRepo- save and retrieve registrations
resultRepo-save and retrieve module results
programmemoduleRepo-retireve which modules belong to programmes

**//studentrepo**
boolean add(Student student);
Student findById(String studentId);
List<Student> findAll();







**CLI**

add students, programmes, modules
register students on programmers
record module results
calc qca
generate transcripts
find out progression status



**delegation:**
Member	Classes
1	Student, Programme, Registration, their three repositories, RegistrationService
2	Module, ModuleResult, their repositories, ProgrammeModuleRepository
3	QcaCalculator, ProgressionService
4	Main, TranscriptService, CLI integration


member 1 and 2 agree on how csv files are handled
member 3 and 4 agree on how cli calls calc methods



example:
terminal:
Enter student ID: 11111
Enter student name: Josh Crowe
Student added successfully

process:
--main reads student id using scanner
--creates a student object using the values
--calls repo.add(student)
--studentrepo checks id is not already stored
--student repo calls student.getStudentId() and student.getName()
--studentrepo appends the values to students.csv
--returned true, so displays "successfully"

another example:
registration:

registration.java-stores the details
registrationrepo-saves the details to csv
registration service-**(has references to studentrepo, programme repo and registrationrepo)
so uses them all to check student and programme exists. crwates a registration model object, using registration repo to save it.