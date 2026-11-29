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
