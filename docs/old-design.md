design template
------------------------------------
these are just deciding on what names we use for the instance fields:

**Models:**
    
*Student:* 
studentId: String, name: String


*Programme:* 
programmeCode: String, title: String, level: String, durationYears: int, type : String, department: String

level is undergrad/post grade, type is taught/research

*Module:*
moduleCode: String, title: String, credits: double

*Registration:*
registrationId: String, studnetId: String, programmeCode: String, academicYear: String, status: String

registration academic year is year student enrolled not their current year

*ModuleResult:*
registrationId: String, moduleCode: String, academicYear: String, programmeYear: int, semester: int, grade: String, attemptNumber: int

moduleresult.academicyear is academic year the result was recorded
------------------------------------------------

**Interfaces: (public methods we all agree on)**

*StudentRepository.java:*

boolean add(Student student) throws IOException; -save student to csv

Student findById(String studentId) throws IOException; -gets a student using their ID

List <Student> findAll() throws IOException; - retrieve all students

*ProgrammeRepository.java*

boolean add(Programme programme) throws IOException;

Programe findByCode(String programmeCode) throws IOException;

List<Programme> findAll() throws IOException;

*RegistrationRepository.java*

boolean add(Registration registration) throws IOException
;
Registration findById(String registrationId) throws IOException;

List<Registration> findByStudentId(String studentId) throws IOException;

List<Registration> findAll() throws IOException;


*RegistrationService.java*
Registration registerStudent(
    String studentId, String programmeCode,
    String academicYear
) throws IOException;

**below is for member 2**

*MoudleRepository.java*

boolean add(Module module) throws IOException;
Module findByCode(String moduleCode) throws IOException
;
List<Module> findAll() throws IOException;

*ResultRepository.java*

boolean add(ModuelResult result) throws IOException;

List<MouduleResult> findByRegistrationId(String registrationId) throws IOException;

*ProgrammeModuleRepositroy.java*

List<String> findModuleCodes(
    String programme Code, int programmeYear, int semester 
    ) throws IOException;


**below is for member 3**

*QcaCalculator.java*

Double calculateSemesterQca(
    String registrationId, String academicYear,
    int semester
) throws IOException;

Double calculateYearQca(
    String registrationId,
    int programmeYear
) throws IOException;

Double calculateOverallQca(
    String registrationId
) throws IOException;

*ProgressionService.java*

String assessProgression(
    String registrationId, String academicYear
) throws IOException;

**below is for member 4**

*Transcript.java*

String generateTranscript(String registrationId) throws IOException;

main java just calls the public methods from all other 3 members, creates the repo objects and passes them into services through their constructors
------------------------------------------------

**Assumptions**
(we all agree this what will happen for the following)
record not found, return null
search with no matched records, return an empty list
duplicate record we reject
csv location, all files are in data/
csv headers all match the model fields
saving records-  repositories handle csv writes
repo methods that access files declare "throws IO Exception"
services that call these methods can pass the file error back to the method that called it
main catches IOException and displays a error message
must tell first if making changes to shared model fields, csv formats or public methods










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

each repo has a no arg constructor and uses its assigned csv file in data/. mainc reates the repo objects and passes them into the services through their constructors.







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


member 4 uses public methods from the other 3 when making cli. member 3 uses agreed moduleresult fields and repo methods from member 2. 

for file handling, repository methods that access csv files use **throws IOException**, services that call these methods can also pass the exception back. main handles the exception and displays a message.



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