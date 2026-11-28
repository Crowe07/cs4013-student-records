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