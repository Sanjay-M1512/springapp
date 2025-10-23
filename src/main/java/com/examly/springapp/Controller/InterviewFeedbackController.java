package com.examly.springapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.Entity.InterviewFeedback;
import com.examly.springapp.Service.InterviewFeedbackService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/feedback")
public class InterviewFeedbackController {

    @Autowired
    private InterviewFeedbackService service;

    @PostMapping("/add")
    public InterviewFeedback addFeedback(@RequestBody InterviewFeedback feedback) {
        return service.saveFeedback(feedback);
    }

    @GetMapping("/all")
    public List<InterviewFeedback> getAllFeedback() {
        return service.getAllFeedback();
    }

    @GetMapping("/{id}")
    public Optional<InterviewFeedback> getFeedbackById(@PathVariable Long id) {
        return service.getFeedbackById(id);
    }

    @PutMapping("/update/{id}")
    public InterviewFeedback updateFeedback(@PathVariable Long id, @RequestBody InterviewFeedback feedback) {
        return service.updateFeedback(id, feedback);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteFeedback(@PathVariable Long id) {
        return service.deleteFeedback(id);
    }
    @GetMapping("/user/{userId}")
    public List<InterviewFeedback> getFeedbackByUserId(@PathVariable Long userId) {
        return service.getFeedbackByUserId(userId);
    }

}
