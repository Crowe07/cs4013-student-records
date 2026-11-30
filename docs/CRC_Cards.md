# CRC Cards - Repository Layer

| Class | Responsibilities | Collaborators |
|---|---|---|
| Module | Stores module code, title and credits. | ModuleRepository, CSVModuleRepository |
| ModuleResult | Stores grades, registration details and attempt numbers. | ResultRepository, CSVResultRepository |
| ModuleRepository | Defines module storage and retrieval operations. | Module, CSVModuleRepository |
| ResultRepository | Defines result storage and retrieval operations. | ModuleResult, CSVResultRepository |
| ProgrammeModuleRepository | Defines programme module retrieval operations. | CSVProgrammeModuleRepository |
| CSVModuleRepository | Reads and writes modules and prevents duplicates. | ModuleRepository, Module |
| CSVResultRepository | Stores results, prevents duplicates and supports repeat attempts. | ResultRepository, ModuleResult |
| CSVProgrammeModuleRepository | Retrieves module codes by programme, year and semester. | ProgrammeModuleRepository |



## Student and Registration CRC Cards

| Class | Responsibilities | Collaborators |
|---|---|---|
| Student | Stores student ID and name. | None |
| Programme | Stores programme code, title, level, duration, type and department. | None |
| Registration | Stores registration ID, student ID, programme code, academic year and status. | None |
| StudentRepository | Defines operations for adding, finding and listing students. | Student |
| ProgrammeRepository | Defines operations for adding, finding and listing programmes. | Programme |
| RegistrationRepository | Defines operations for adding and retrieving registrations, including searching by student ID. | Registration |
| CSVStudentRepository | Reads and writes student records in students.csv and prevents duplicate student IDs. | Student, StudentRepository |
| CSVProgrammeRepository | Reads and writes programme records in programmes.csv and prevents duplicate programme codes. | Programme, ProgrammeRepository |
| CSVRegistrationRepository | Reads and writes registration records in registrations.csv and prevents duplicate registration IDs. | Registration, RegistrationRepository |
| RegistrationService | Checks that students and programmes exist, prevents duplicate programme registrations, creates registration IDs and saves valid registrations. | StudentRepository, ProgrammeRepository, RegistrationRepository, Registration |

## Service and CLI CRC Cards

| Class | Responsibilities | Collaborators |
|---|---|---|
| QcaCalculator | Calculates semester, programme-year and overall QCA using module grades and credits. Uses the latest recorded attempts and handles grades excluded from QCA calculations. | ModuleRepository, ResultRepository, Module, ModuleResult |
| ProgressionService | Assesses whether a student meets the minimum progression standard by checking prescribed modules, recorded grades and QCA. Identifies failed modules and insufficient data. | RegistrationRepository, ResultRepository, ProgrammeModuleRepository, QcaCalculator, Registration, ModuleResult |
| Transcript | Generates student transcripts containing student details, module results, semester and overall QCA, and progression status. Checks that the registration belongs to the student. | StudentRepository, ModuleRepository, ResultRepository, RegistrationRepository, QcaCalculator, ProgressionService |
| CLIMenu | Provides the Student, Faculty and Exam portals. Accepts user input, displays records and calls repositories and services to perform operations. | StudentRepository, ModuleRepository, ResultRepository, ProgrammeRepository, RegistrationService, QcaCalculator, ProgressionService, Transcript, InputHelp |
| InputHelp | Reads and validates user input, including menu selections, numerical values and module grades. | CLIMenu |
| Main | Initialises repositories and services, passes dependencies into CLIMenu and launches the application. | CLIMenu, repository implementations, RegistrationService, QcaCalculator, ProgressionService, Transcript |
