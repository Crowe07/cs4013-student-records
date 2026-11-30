# UML Class Diagram - Repository Layer

```mermaid
classDiagram
    class ModuleRepository {
        <<interface>>
        +add(Module module) boolean
        +findByCode(String moduleCode) Module
        +findAll() List~Module~
    }

    class ResultRepository {
        <<interface>>
        +add(ModuleResult result) boolean
        +findByRegistrationId(String registrationId) List~ModuleResult~
    }

    class ProgrammeModuleRepository {
        <<interface>>
        +findModuleCodes(String programmeCode, int programmeYear, int semester) List~String~
    }

    class CSVModuleRepository {
        -String filePath
        +add(Module module) boolean
        +findByCode(String moduleCode) Module
        +findAll() List~Module~
    }

    class CSVResultRepository {
        -String filePath
        +add(ModuleResult result) boolean
        +findByRegistrationId(String registrationId) List~ModuleResult~
    }

    class CSVProgrammeModuleRepository {
        -String filePath
        +findModuleCodes(String programmeCode, int programmeYear, int semester) List~String~
    }

    class Module {
        -String moduleCode
        -String title
        -int credits
        +getModuleCode() String
        +getTitle() String
        +getCredits() int
    }

    class ModuleResult {
        -String registrationId
        -String moduleCode
        -String academicYear
        -int programmeYear
        -int semester
        -String grade
        -int numberOfAttempts
        +getRegistrationId() String
        +getModuleCode() String
        +getAcademicYear() String
        +getProgrammeYear() int
        +getSemester() int
        +getGrade() String
        +getNumberOfAttempts() int
    }

    ModuleRepository <|.. CSVModuleRepository
    ResultRepository <|.. CSVResultRepository
    ProgrammeModuleRepository <|.. CSVProgrammeModuleRepository

    CSVModuleRepository ..> Module
    CSVResultRepository ..> ModuleResult
    ModuleRepository ..> Module
    ResultRepository ..> ModuleResult
```

## Student, Programme and Registration UML Class Diagram

```mermaid
classDiagram
    class Student {
        -String studentId
        -String name
        +getStudentId() String
        +getName() String
    }

    class Programme {
        -String programmeCode
        -String title
        -String level
        -int durationYears
        -String type
        -String department
        +getProgrammeCode() String
        +getTitle() String
        +getLevel() String
        +getDurationYears() int
        +getType() String
        +getDepartment() String
    }

    class Registration {
        -String registrationId
        -String studentId
        -String programmeCode
        -String academicYear
        -String status
        +getRegistrationId() String
        +getStudentId() String
        +getProgrammeCode() String
        +getAcademicYear() String
        +getStatus() String
    }

    class StudentRepository {
        <<interface>>
        +add(Student student) boolean
        +findById(String studentId) Student
        +findAll() List~Student~
    }

    class ProgrammeRepository {
        <<interface>>
        +add(Programme programme) boolean
        +findByCode(String programmeCode) Programme
        +findAll() List~Programme~
    }

    class RegistrationRepository {
        <<interface>>
        +add(Registration registration) boolean
        +findById(String registrationId) Registration
        +findByStudentId(String studentId) List~Registration~
        +findAll() List~Registration~
    }

    class CSVStudentRepository {
        -String FILE_PATH
        +add(Student student) boolean
        +findById(String studentId) Student
        +findAll() List~Student~
    }

    class CSVProgrammeRepository {
        -String FILE_PATH
        +add(Programme programme) boolean
        +findByCode(String programmeCode) Programme
        +findAll() List~Programme~
    }

    class CSVRegistrationRepository {
        -String FILE_PATH
        +add(Registration registration) boolean
        +findById(String registrationId) Registration
        +findByStudentId(String studentId) List~Registration~
        +findAll() List~Registration~
    }

    class RegistrationService {
        -StudentRepository studentRepo
        -ProgrammeRepository programmeRepo
        -RegistrationRepository registrationRepo
        +registerStudent(String studentId, String programmeCode, String academicYear) Registration
    }

    StudentRepository <|.. CSVStudentRepository
    ProgrammeRepository <|.. CSVProgrammeRepository
    RegistrationRepository <|.. CSVRegistrationRepository

    StudentRepository ..> Student
    ProgrammeRepository ..> Programme
    RegistrationRepository ..> Registration

    CSVStudentRepository ..> Student
    CSVProgrammeRepository ..> Programme
    CSVRegistrationRepository ..> Registration

    RegistrationService --> StudentRepository
    RegistrationService --> ProgrammeRepository
    RegistrationService --> RegistrationRepository
    RegistrationService ..> Registration
```


## Service and CLI UML Class Diagram

```mermaid
classDiagram

    class Main {
        +main(String[] args) void
    }

    class CLIMenu {
        -StudentRepository studentRepository
        -ModuleRepository moduleRepository
        -ResultRepository resultRepository
        -ProgrammeRepository programmeRepository
        -RegistrationService registrationService
        -QcaCalculator qcaCalculator
        -ProgressionService progressionService
        -Transcript transcript
        +start() void
        -studentMenu() void
        -facultyMenu() void
        -examMenu() void
    }

    class InputHelp {
        +readString(String prompt) String
        +readInt(String prompt, int min, int max) int
        +readGrade(String prompt) String
    }

    class RegistrationService {
        -StudentRepository studentRepo
        -ProgrammeRepository programmeRepo
        -RegistrationRepository registrationRepo
        +registerStudent(String studentId, String programmeCode, String academicYear) Registration
    }

    class QcaCalculator {
        -ModuleRepository moduleRepository
        -ResultRepository resultRepository
        +calculateSemesterQca(String registrationId, String academicYear, int semester) Double
        +calculateYearQca(String registrationId, int programmeYear) Double
        +calculateOverallQca(String registrationId) Double
    }

    class ProgressionService {
        -RegistrationRepository registrationRepository
        -ResultRepository resultRepository
        -ProgrammeModuleRepository programmeModuleRepository
        -QcaCalculator qcaCalculator
        +assessProgression(String registrationId, String academicYear) String
    }

    class Transcript {
        -StudentRepository studentRepository
        -ModuleRepository moduleRepository
        -ResultRepository resultRepository
        -RegistrationRepository registrationRepository
        -QcaCalculator qcaCalculator
        -ProgressionService progressionService
        +generateTranscript(String studentID, String registrationID) String
        -formatQca(Double qca) String
    }

    class StudentRepository {
        <<interface>>
    }

    class ProgrammeRepository {
        <<interface>>
    }

    class RegistrationRepository {
        <<interface>>
    }

    class ModuleRepository {
        <<interface>>
    }

    class ResultRepository {
        <<interface>>
    }

    class ProgrammeModuleRepository {
        <<interface>>
    }

    Main ..> CLIMenu : creates
    Main ..> RegistrationService : creates
    Main ..> QcaCalculator : creates
    Main ..> ProgressionService : creates
    Main ..> Transcript : creates

    CLIMenu ..> InputHelp : uses
    CLIMenu --> RegistrationService
    CLIMenu --> QcaCalculator
    CLIMenu --> ProgressionService
    CLIMenu --> Transcript

    CLIMenu --> StudentRepository
    CLIMenu --> ModuleRepository
    CLIMenu --> ResultRepository
    CLIMenu --> ProgrammeRepository

    RegistrationService --> StudentRepository
    RegistrationService --> ProgrammeRepository
    RegistrationService --> RegistrationRepository

    QcaCalculator --> ModuleRepository
    QcaCalculator --> ResultRepository

    ProgressionService --> RegistrationRepository
    ProgressionService --> ResultRepository
    ProgressionService --> ProgrammeModuleRepository
    ProgressionService --> QcaCalculator

    Transcript --> StudentRepository
    Transcript --> ModuleRepository
    Transcript --> ResultRepository
    Transcript --> RegistrationRepository
    Transcript --> QcaCalculator
    Transcript --> ProgressionService
```