package com.example.skillgap_finder.controller;

import com.example.skillgap_finder.model.Skill;
import com.example.skillgap_finder.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/skills")
public class SkillController {

    private final SkillService skillService;

    @PostMapping
    public ResponseEntity<Skill> addSkill(@RequestBody Skill skill) {
        return ResponseEntity.ok(skillService.addSkill(skill));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Skill>> getAllSkills() {
        return ResponseEntity.ok(skillService.getAllSkills());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSkill(@PathVariable Long id) {
        if (skillService.deleteSkill(id)) {
            return ResponseEntity.ok("Skill deleted successfully!");
        }
        return ResponseEntity.badRequest().body("Skill not found!");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Skill> getSkillById(@PathVariable Long id) {
        Skill skill = skillService.getSkillById(id);
        return skill != null ? ResponseEntity.ok(skill) : ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<Skill> getSkillByName(@RequestParam String name) {
        Skill skill = skillService.getSkillByName(name);
        return skill != null ? ResponseEntity.ok(skill) : ResponseEntity.notFound().build();
    }
}
