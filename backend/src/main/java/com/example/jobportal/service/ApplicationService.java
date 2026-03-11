package com.example.jobportal.service;

import com.example.jobportal.model.Application;
import com.example.jobportal.model.Job;
import com.example.jobportal.model.User;
import com.example.jobportal.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private JobService jobService;

    public Application applyForJob(Long candidateId, Long jobId) {
        Optional<User> candidateOpt = userService.getUserById(candidateId);
        Optional<Job> jobOpt = jobService.getJobById(jobId);

        if (candidateOpt.isPresent() && jobOpt.isPresent()) {
            User candidate = candidateOpt.get();
            Job job = jobOpt.get();

            double matchScore = calculateMatchScore(candidate.getSkills(), job.getRequiredSkills());

            Application application = new Application(candidateId, jobId, matchScore, "APPLIED");
            return applicationRepository.save(application);
        }
        throw new RuntimeException("Candidate or Job not found");
    }

    private double calculateMatchScore(String candidateSkills, String jobSkills) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String fastApiUrl = "http://localhost:8000/api/match";
            
            Map<String, String> request = new HashMap<>();
            request.put("candidate_skills", candidateSkills != null ? candidateSkills : "");
            request.put("job_skills", jobSkills != null ? jobSkills : "");
            
            ResponseEntity<Map> response = restTemplate.postForEntity(fastApiUrl, request, Map.class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                Object scoreObj = response.getBody().get("match_score");
                if (scoreObj instanceof Number) {
                    return ((Number) scoreObj).doubleValue();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public List<Application> getApplicationsByCandidate(Long candidateId) {
        return applicationRepository.findByCandidateId(candidateId);
    }

    public List<Application> getApplicationsByJob(Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }
}
