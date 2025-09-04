package com.example.skillgap_finder.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@AllArgsConstructor
public class SkillReportDto {
    private String skillName;
    private Double averageRating;
}
