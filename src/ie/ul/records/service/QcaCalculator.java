package ie.ul.records.service;

import ie.ul.records.model.Module;
import ie.ul.records.model.ModuleResult;
import ie.ul.records.repository.ModuleRepository;
import ie.ul.records.repository.ResultRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Locale;

/** Calculates credit-weighted QCA from recorded module results. */
public class QcaCalculator {
    private final ModuleRepository moduleRepository;
    private final ResultRepository resultRepository;

    public QcaCalculator(ModuleRepository moduleRepository, ResultRepository resultRepository) {
        this.moduleRepository = moduleRepository;
        this.resultRepository = resultRepository;
    }

    /** Returns the semester QCA, or null if there are no quality credits. */
    public Double calculateSemesterQca(String registrationId, String academicYear,
                                       int semester) throws IOException {
        List<ModuleResult> selected = new ArrayList<>();
        for (ModuleResult result : resultRepository.findByRegistrationId(registrationId)) {
            if (result.getAcademicYear().equals(academicYear) && result.getSemester() == semester) {
                selected.add(result);
            }
        }
        return calculateQca(selected);
    }

    /** Returns the QCA for a programme year, including recorded repeat attempts. */
    public Double calculateYearQca(String registrationId, int programmeYear) throws IOException {
        List<ModuleResult> selected = new ArrayList<>();
        for (ModuleResult result : resultRepository.findByRegistrationId(registrationId)) {
            if (result.getProgrammeYear() == programmeYear) {
                selected.add(result);
            }
        }
        return calculateQca(selected);
    }

    /** Returns the overall QCA with no additional year weighting. */
    public Double calculateOverallQca(String registrationId) throws IOException {
        return calculateQca(resultRepository.findByRegistrationId(registrationId));
    }

    // Keep the latest attempt for each module within its programme year.
    List<ModuleResult> latestAttempts(List<ModuleResult> results) {
        Map<String, ModuleResult> latest = new LinkedHashMap<>();
        for (ModuleResult result : results) {
            String key = result.getProgrammeYear() + ":" + result.getModuleCode().toUpperCase(Locale.ROOT);
            ModuleResult previous = latest.get(key);
            if (previous == null || result.getAcademicYear().compareTo(previous.getAcademicYear()) > 0
                    || (result.getAcademicYear().equals(previous.getAcademicYear())
                    && result.getNumberOfAttempts() >= previous.getNumberOfAttempts())) {
                latest.put(key, result);
            }
        }
        return new ArrayList<>(latest.values());
    }

    private Double gradePoints(String grade) throws IOException {
        switch (grade.trim().toUpperCase(java.util.Locale.ROOT)) {
            case "A1": return 4.0;
            case "A2": return 3.6;
            case "B1": return 3.2;
            case "B2": return 3.0;
            case "B3": return 2.8;
            case "C1": return 2.6;
            case "C2": return 2.4;
            case "C3": return 2.0;
            case "D1": return 1.6;
            case "D2": return 1.2; // Legacy grade in the supplied test data.
            case "F": case "NG": return 0.0;
            case "P": case "N": case "G": case "I": case "M": case "EX": return null;
            default: throw new IOException("Unknown grade: " + grade);
        }
    }

    Double calculateQca(List<ModuleResult> results) throws IOException {
        double totalPoints = 0;
        double totalCredits = 0;
        for (ModuleResult result : latestAttempts(results)) {
            Double points = gradePoints(result.getGrade());
            if (points == null) {
                continue;
            }
            Module module = moduleRepository.findByCode(result.getModuleCode());
            if (module == null || module.getCredits() <= 0) {
                throw new IOException("Missing or invalid module: " + result.getModuleCode());
            }
            totalPoints += points * module.getCredits();
            totalCredits += module.getCredits();
        }
        return totalCredits == 0 ? null : totalPoints / totalCredits;
    }
}


