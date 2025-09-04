package com.example.skillgap_finder.controller;

import com.example.skillgap_finder.model.Rating;
import com.example.skillgap_finder.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @PostMapping("/submit")
    public ResponseEntity<Rating> submitRating(
            @RequestParam Long employeeId,
            @RequestParam Long skillId,
            @RequestParam int rating
    ) {
        Rating savedRating = ratingService.submitRating(employeeId, skillId, rating);
        return ResponseEntity.ok(savedRating);
    }

    @GetMapping("/skill/{skillId}")
    public ResponseEntity<List<Rating>> getRatingsForSkill(@PathVariable Long skillId) {
        List<Rating> ratings = ratingService.getRatingsForSkill(skillId);
        return ResponseEntity.ok(ratings);
    }

    @GetMapping("/skill/{skillId}/average")
    public ResponseEntity<Double> getAverageRating(@PathVariable Long skillId) {
        Double average = ratingService.getAverageRatingForSkill(skillId);
        return ResponseEntity.ok(average);
    }
}
