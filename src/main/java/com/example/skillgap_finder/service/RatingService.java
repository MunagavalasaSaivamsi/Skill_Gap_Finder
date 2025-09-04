package com.example.skillgap_finder.service;

import com.example.skillgap_finder.model.Employee;
import com.example.skillgap_finder.model.Rating;
import com.example.skillgap_finder.model.Skill;
import com.example.skillgap_finder.repository.EmployeeRepository;
import com.example.skillgap_finder.repository.RatingRepository;
import com.example.skillgap_finder.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final EmployeeRepository employeeRepository;
    private final SkillRepository skillRepository;

    public Rating submitRating(Long employeeId, Long skillId, int ratingValue) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        Rating rating = new Rating();
        rating.setEmployee(employee);
        rating.setSkill(skill);
        rating.setRating(ratingValue);

        return ratingRepository.save(rating);
    }

    public List<Rating> getRatingsForSkill(Long skillId) {
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found"));
        return ratingRepository.findBySkill(skill);
    }
    public Double getAverageRating(Long skillId) {
        List<Rating> ratings = ratingRepository.findAll(); // or findBySkillId(skillId)
        return ratings.stream()
                .filter(r -> r.getSkill().getId().equals(skillId))
                .mapToInt(Rating::getScore)
                .average()
                .orElse(0.0);
    }

    public Double getAverageRatingForSkill(Long skillId) {
        return ratingRepository.findAverageRatingBySkillId(skillId);
    }
}
