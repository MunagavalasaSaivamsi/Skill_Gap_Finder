package com.example.skillgap_finder.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class RatingDto {
    private Long userId;
    private Long skillId;
    private Integer rating;
}
