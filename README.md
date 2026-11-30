## CS4013 - UL Student Records System

**Project Overview**

The system manages student records, academic programmes, registrations, modules and module results. It also calculates QCA, generates student transcripts and provides an assessment of academic progression.

The project uses object-oriented design principles, including encapsulation, interfaces, polymorphism and separation of responsibilities.

**Project Structure**

cs4013-student-records/
├── src/ie/ul/records/
│   ├── Main.java
│   ├── cli/
│   ├── model/
│   ├── repository/
│   └── service/
├── data/
├── test/
├── docs/
└── README.md

**model**: Classes representing students, programmes, registrations, modules and results.

**repository**: Interfaces and CSV implementations for storing and retrieving records.

**service**: Registration, QCA calculation, progression assessment and transcript generation.

**cli**: Interactive menus and input-handling methods.

**data**: CSV files containing sample records.

**test**: Java test classes.

**docs**: CRC cards, UML diagrams, design notes, testing documentation and Javadoc.

**Requirements**
Java Development Kit (JDK) 11 or later


## Compiling and Running

Use terminal from projects root directory,

Compile:
javac -d out -sourcepath src src\ie\ul\records\Main.java

Run:
java -cp out ie.ul.records.Main

Application has to be launched from project root or else it can't locate the CSV files in data directory.

Application Features

**Student Portal**

View a student's academic transcript.

View semester and overall QCA.

**Faculty Portal**

Record module results.

Search for student transcripts.

**Exam Portal**

Add students.

Add academic programmes.

Add modules.

Register students on programmes.

Review academic progression.

**CSV Data Storage**
System uses six CSV files:

students.csv-studentids and names
programmes.csv-programme details
registrations.csv-student registrations
modules.csv-module information and credits
programme_modules.csv-required modules for each programme year and semester
results.csv-module grades and assessment attempts

Repository interfaces separate data-access operations from their CSV implementations.

The included sample data is fictional and intended for testing and demonstration.

## QCA and Progression

QCA is calculated as follows:

QCA = Sum of (grade points × module credits) / Sum of included module credits

The system uses the grade-point mappings defined in QcaCalculator.java.

ProgressionService checks recorded results against the prescribed modules and uses simplified progression criteria to return:

MEETS_MINIMUM_STANDARD

REQUIRES_REVIEW

INSUFFICIENT_DATA

## Running Tests

Three Java test classes are provided. Tests use separate directories to avoid modifying the main application CSV files.

Run the following commands from the project root using PowerShell:

**Repository Tests**
javac -d out -sourcepath src test\RepositoryTest.java
mkdir repository-test
cd repository-test
java -cp ..\out RepositoryTest
cd ..

Expected: 13 passed, 0 failed.

**Registration Tests**
javac -d out -sourcepath src test\RegistrationTest.java
mkdir registration-test
cd registration-test
java -cp ..\out RegistrationTest
cd ..

Expected: 32 passed, 0 failed.

**Progression Tests**
javac -d out -sourcepath src test\ProgressionTest.java
mkdir progression-test
cd progression-test
java -cp ..\out ProgressionTest
cd ..

Expected: 5 passed, 0 failed.

## Design Documentation

Docs directory contains:

CRC cards for identifying class responsibilities and collaborators.

UML class diagrams.

Repository testing documentation.

Design notes.

Generated Java API documentation (Javadoc).

**To regen Javadoc:**
javadoc -d docs\javadoc -sourcepath src -subpackages ie.ul.records


## Limitations of the Project

*CSV files must follow expected column structure
*CSV parser does not support commas embedded inside field values
*Text fields have limited input validation
*Sample data is simplified for testing
*Progression assessment has simplified rules rather than using full UL regulations.
*System uses local CSV storage instead of a database.

## Contributors

Josh Crowe - 25460498
Adhvaith Divakaran – 25478079 
Hasan Muhammed – 25457616
Charlotte McLoughlin - 25426907

