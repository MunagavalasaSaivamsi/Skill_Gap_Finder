package com.example.skillgap_finder.controller;

import com.example.skillgap_finder.model.JobRole;
import com.example.skillgap_finder.service.JobRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/jobroles")
public class JobRoleController {

    private final JobRoleService jobRoleService;

    @PostMapping("/add")
    public ResponseEntity<JobRole> saveJobRole(@RequestBody JobRole jobRole) {
        return ResponseEntity.ok(jobRoleService.saveJobRole(jobRole));
    }

    @GetMapping("/all")
    public ResponseEntity<List<JobRole>> getAllJobRoles() {
        return ResponseEntity.ok(jobRoleService.getAllJobRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobRole> getJobRoleById(@PathVariable Long id) {
        JobRole jobRole = jobRoleService.getJobRoleById(id);
        return jobRole != null ? ResponseEntity.ok(jobRole) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobRole> updateJobRole(@PathVariable Long id, @RequestBody JobRole updatedJobRole) {
        JobRole jobRole = jobRoleService.updateJobRole(id, updatedJobRole);
        return jobRole != null ? ResponseEntity.ok(jobRole) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJobRole(@PathVariable Long id) {
        if (jobRoleService.deleteJobRole(id)) {
            return ResponseEntity.ok("Job role deleted successfully!");
        }
        return ResponseEntity.badRequest().body("Job role not found!");
    }
}
