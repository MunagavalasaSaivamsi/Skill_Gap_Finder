package com.example.skillgap_finder.repository;

import com.example.skillgap_finder.model.Employee;
import com.example.skillgap_finder.model.Rating;
import com.example.skillgap_finder.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RatingRepository extends JpaRepository<Rating, Long> {

    List<Rating> findBySkill(Skill skill);
    List<Rating> findByEmployee(Employee employee);

    Double findAverageRatingBySkillId(Long skillId);
}
