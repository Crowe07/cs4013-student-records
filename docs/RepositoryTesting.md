# Repository Testing

## Testing Approach

Functional testing was carried out on the three CSV repository implementations using a separate Java test class named RepositoryTest.java. A temporary copy of the CSV files was used to prevent changes to the original project data during testing.

## Test Results

| Test | Result |
|---|---|
| Retrieve all modules | Pass |
| Find existing module | Pass |
| Find nonexistent module | Pass |
| Add new module | Pass |
| Reject duplicate module | Pass |
| Find student results | Pass |
| Unknown registration | Pass |
| Add new result | Pass |
| Reject duplicate result | Pass |
| Allow repeat attempt | Pass |
| Find programme modules | Pass |
| Unknown programme | Pass |
| Incorrect semester | Pass |

**Total tests:** 13  
**Passed:** 13  
**Failed:** 0

## Issue Identified

During initial testing, a NumberFormatException occurred when adding a new module to the CSV file. This was caused by the original file not ending with a newline, resulting in two records being joined together.

The issue was resolved by ensuring new records started on a separate line in both CSVModuleRepository and CSVResultRepository.

## Conclusion

After the correction, all 13 functional tests passed. The results demonstrate that the implemented repositories support the tested storage, retrieval, duplicate prevention and repeat-attempt operations. Further integration testing is required once the complete system is assembled.