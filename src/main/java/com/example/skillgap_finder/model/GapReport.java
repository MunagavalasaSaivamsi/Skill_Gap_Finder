package com.example.skillgap_finder.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GapReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "job_role_id")
    private JobRole jobRole;

    @ManyToMany
    private List<Skill> missingSkills;

    private String recommendations;
}
