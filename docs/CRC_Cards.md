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
