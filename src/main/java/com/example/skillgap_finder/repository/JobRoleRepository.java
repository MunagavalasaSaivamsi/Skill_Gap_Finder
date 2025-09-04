package com.example.skillgap_finder.repository;

import com.example.skillgap_finder.model.JobRole;
import com.example.skillgap_finder.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobRoleRepository extends JpaRepository<JobRole, Long> {
    Optional<JobRole> findByTitle(String title);
    List<JobRole> findByRequiredSkills(Skill skill);
}
