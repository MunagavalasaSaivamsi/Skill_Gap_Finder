package com.example.skillgap_finder.service;

import com.example.skillgap_finder.model.JobRole;
import com.example.skillgap_finder.repository.JobRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobRoleService {

    private final JobRoleRepository jobRoleRepository;

    public JobRole saveJobRole(JobRole jobRole) {
        return jobRoleRepository.save(jobRole);
    }

    public List<JobRole> getAllJobRoles() {
        return jobRoleRepository.findAll();
    }

    public JobRole getJobRoleById(Long id) {
        return jobRoleRepository.findById(id).orElse(null);
    }

    public JobRole updateJobRole(Long id, JobRole updatedJobRole) {
        return jobRoleRepository.findById(id)
                .map(jobRole -> {
                    jobRole.setTitle(updatedJobRole.getTitle());
                    jobRole.setRequiredSkills(updatedJobRole.getRequiredSkills());
                    return jobRoleRepository.save(jobRole);
                })
                .orElse(null);
    }

    public boolean deleteJobRole(Long id) {
        if (jobRoleRepository.existsById(id)) {
            jobRoleRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
