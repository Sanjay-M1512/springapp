package com.examly.springapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.Entity.JobPosition;
import com.examly.springapp.Service.JobPositionService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/job-positions")
public class JobPositionController {

    @Autowired
    private JobPositionService service;

    @PostMapping("/add")
    public JobPosition addJob(@RequestBody JobPosition job) {
        return service.saveJob(job);
    }

    @GetMapping("/all")
    public List<JobPosition> getAllJobs() {
        return service.getAllJobs();
    }

    @GetMapping("/{id}")
    public Optional<JobPosition> getJobById(@PathVariable Long id) {
        return service.getJobById(id);
    }

    @PutMapping("/update/{id}")
    public JobPosition updateJob(@PathVariable Long id, @RequestBody JobPosition job) {
        return service.updateJob(id, job);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        return service.deleteJob(id);
    }
}
