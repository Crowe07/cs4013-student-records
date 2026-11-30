package ie.ul.records.service;

import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.Registration;
import ie.ul.records.repository.ProgrammeModuleRepository;
import ie.ul.records.repository.RegistrationRepository;
import ie.ul.records.repository.ResultRepository;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Locale;

/**
 * Check if a student meets the minimum standard to progress
 */

public class ProgressionService {
    private final RegistrationRepository registrationRepository;
    private final ResultRepository resultRepository;
    private final ProgrammeModuleRepository programmeModuleRepository;
    private final QcaCalculator qcaCalculator;


public ProgressionService(
            RegistrationRepository registrationRepository,
            ResultRepository resultRepository,
            ProgrammeModuleRepository programmeModuleRepository,
            QcaCalculator qcaCalculator) {
                this.registrationRepository = registrationRepository;
                this.resultRepository = resultRepository;
                this.programmeModuleRepository = programmeModuleRepository;
                this.qcaCalculator = qcaCalculator;
            }

public String assessProgression(
            String registrationId,
            String academicYear) throws IOException {

        Registration registration =
                registrationRepository.findById(registrationId);

        if (registration == null) {
            return "INSUFFICIENT_DATA";
        }

        List<ModuleResult> allResults =
                resultRepository.findByRegistrationId(registrationId);

        List<ModuleResult> yearResults = new ArrayList<>();

        for (ModuleResult result : allResults) {
            if (result.getAcademicYear().equals(academicYear)) {
                yearResults.add(result);
            }
        }

        if (yearResults.isEmpty()) {
            return "INSUFFICIENT_DATA";
        }

        int programmeYear = yearResults.get(0).getProgrammeYear();

        for (ModuleResult result : yearResults) {
            if (result.getProgrammeYear() != programmeYear) {
                return "INSUFFICIENT_DATA";
            }
        }
            

        //finds modules for both semesters
        List<String> requiredModules = new ArrayList<>();

        requiredModules.addAll(programmeModuleRepository.findModuleCodes(
                registration.getProgrammeCode(), programmeYear, 1));

        requiredModules.addAll(programmeModuleRepository.findModuleCodes(
                registration.getProgrammeCode(), programmeYear, 2));

        if (requiredModules.isEmpty()) {
            return "INSUFFICIENT_DATA";
        }

        //find latest recorded attempt for each module
        Map<String, ModuleResult> latestResults = new HashMap<>();

        for (ModuleResult result : allResults) {

            if (result.getProgrammeYear() != programmeYear
                    || result.getAcademicYear().compareTo(academicYear) > 0) {
                continue;
            }

            String code = result.getModuleCode()
                    .toUpperCase(Locale.ROOT);

            ModuleResult previous = latestResults.get(code);

            if (previous == null
                    || result.getAcademicYear().compareTo(
                            previous.getAcademicYear()) > 0
                    || (result.getAcademicYear().equals(
                            previous.getAcademicYear())
                    && result.getNumberOfAttempts()
                            > previous.getNumberOfAttempts())) {

                latestResults.put(code, result);
            }
        }

        boolean missingData = false;
        boolean deficientGrade = false;

        for (String moduleCode : requiredModules) {

            ModuleResult result = latestResults.get(
                    moduleCode.toUpperCase(Locale.ROOT));

            if (result == null) {
                missingData = true;
                continue;
            }

            String grade = result.getGrade()
                    .trim().toUpperCase(Locale.ROOT);

            if (grade.equals("F") || grade.equals("NG")
                    || grade.equals("I")) {
                deficientGrade = true;
            }
            else if (!(grade.equals("A1") || grade.equals("A2")
                    || grade.equals("B1") || grade.equals("B2")
                    || grade.equals("B3") || grade.equals("C1")
                    || grade.equals("C2") || grade.equals("C3")
                    || grade.equals("D1") || grade.equals("D2")
                    || grade.equals("P"))) {
                missingData = true;
            }
        }

        Double qca = qcaCalculator.calculateOverallQca(registrationId);

        if (qca != null && (qca < 2.00 || deficientGrade)) {
            return "REQUIRES_REVIEW";
        }

        if (qca == null || missingData) {
            return "INSUFFICIENT_DATA";
        }

        return "MEETS_MINIMUM_STANDARD";
    }
}


        