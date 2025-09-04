package com.example.skillgap_finder.service;

import com.example.skillgap_finder.model.Employee;
import com.example.skillgap_finder.model.Rating;
import com.example.skillgap_finder.model.Skill;
import com.example.skillgap_finder.repository.EmployeeRepository;
import com.example.skillgap_finder.repository.RatingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GapReportService {

    private final EmployeeRepository employeeRepository;
    private final RatingRepository ratingRepository;

    public Map<String, Object> generateReport(Long userId) {
        return employeeRepository.findById(userId)
                .map(employee -> {
                    List<Skill> weakSkills = getWeakSkills(employee); // pass Employee object
                    return Map.of(
                            "user", employee.getFullName(),
                            "weakSkills", weakSkills,
                            "recommendations", suggestResources(weakSkills)
                    );
                })
                .orElse(Collections.emptyMap());
    }

    private List<Skill> getWeakSkills(Employee employee) {
        List<Rating> ratings = ratingRepository.findByEmployee(employee); // fetch by employee
        List<Skill> weakSkills = new ArrayList<>();
        for (Rating r : ratings) {
            if (r.getRating() < 3) {  // assuming your Rating entity field is 'rating'
                weakSkills.add(r.getSkill());
            }
        }
        return weakSkills;
    }

    private List<String> suggestResources(List<Skill> weakSkills) {
        return weakSkills.stream()
                .map(skill -> "Learn " + skill.getName() + " from Udemy/YouTube.")
                .toList();
    }
}
