package com.examly.springapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.Entity.JobPosition;
import com.examly.springapp.Repository.JobPositionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JobPositionService {

    @Autowired
    private JobPositionRepository repository;

    public JobPosition saveJob(JobPosition job) {
        return repository.save(job);
    }

    public List<JobPosition> getAllJobs() {
        return repository.findAll();
    }

    public Optional<JobPosition> getJobById(Long id) {
        return repository.findById(id);
    }

    public String deleteJob(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Job deleted successfully!";
        } else {
            return "Job ID not found: " + id;
        }
    }

    public JobPosition updateJob(Long id, JobPosition updatedJob) {
        return repository.findById(id).map(job -> {
            job.setTitle(updatedJob.getTitle());
            job.setDescription(updatedJob.getDescription());
            job.setDepartment(updatedJob.getDepartment());
            job.setLocation(updatedJob.getLocation());
            job.setEmploymentType(updatedJob.getEmploymentType());
            job.setSalaryMin(updatedJob.getSalaryMin());
            job.setSalaryMax(updatedJob.getSalaryMax());
            job.setRequirements(updatedJob.getRequirements());
            job.setResponsibilities(updatedJob.getResponsibilities());
            job.setStatus(updatedJob.getStatus());
            job.setUpdatedDate(LocalDateTime.now());
            return repository.save(job);
        }).orElse(null);
    }
}
