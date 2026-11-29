# cs4013-student-records

## Repository Layer

The repository layer handles CSV storage and retrieval for
modules, student results and programme module mappings.

### Running Repository Tests

Compile the repository and model classes:

```bash
javac -d bin src/ie/ul/records/model/{Module,ModuleResult}.java src/ie/ul/records/repository/{ModuleRepository,ResultRepository,ProgrammeModuleRepository,CSVModuleRepository,CSVResultRepository,CSVProgrammeModuleRepository}.java
```

Compile the test class:

```bash
javac -cp bin -d bin test/RepositoryTest.java
```

Run tests using temporary CSV files:

```bash
PROJECT="$PWD"
TESTDIR=$(mktemp -d)
cp -R data "$TESTDIR/"
(cd "$TESTDIR" && java -cp "$PROJECT/bin" RepositoryTest)
```

All 13 tests passed using the original sample data.

### Current Limitations

- CSV files must follow the agreed column structure.
- Fields containing embedded commas are not supported.
- Tests use specific sample records.
- Academic progression and QCA calculations are handled
  separately by the service layer.

### Documentation

Repository design, CRC cards, testing documentation and
generated Javadoc can be found in the docs folder.
