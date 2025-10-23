package com.examly.springapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.Entity.InterviewFeedback;
import com.examly.springapp.Repository.InterviewFeedbackRepository;

import java.util.List;
import java.util.Optional;

@Service
public class InterviewFeedbackService {

    @Autowired
    private InterviewFeedbackRepository repository;

    public InterviewFeedback saveFeedback(InterviewFeedback feedback) {
        return repository.save(feedback);
    }

    public List<InterviewFeedback> getAllFeedback() {
        return repository.findAll();
    }

    public Optional<InterviewFeedback> getFeedbackById(Long id) {
        return repository.findById(id);
    }

    public String deleteFeedback(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Feedback deleted successfully!";
        } else {
            return "Feedback ID not found: " + id;
        }
    }

    public InterviewFeedback updateFeedback(Long id, InterviewFeedback updatedFeedback) {
        return repository.findById(id).map(feedback -> {
            feedback.setInterviewer(updatedFeedback.getInterviewer());
            feedback.setOverallRating(updatedFeedback.getOverallRating());
            feedback.setTechnicalSkillsRating(updatedFeedback.getTechnicalSkillsRating());
            feedback.setCommunicationRating(updatedFeedback.getCommunicationRating());
            feedback.setCulturalFitRating(updatedFeedback.getCulturalFitRating());
            feedback.setProblemSolvingRating(updatedFeedback.getProblemSolvingRating());
            feedback.setStrengths(updatedFeedback.getStrengths());
            feedback.setWeaknesses(updatedFeedback.getWeaknesses());
            feedback.setDetailedFeedback(updatedFeedback.getDetailedFeedback());
            feedback.setRecommendation(updatedFeedback.getRecommendation());
            feedback.setWouldInterviewAgain(updatedFeedback.getWouldInterviewAgain());
            feedback.setSubmittedDate(updatedFeedback.getSubmittedDate());
            return repository.save(feedback);
        }).orElse(null);
    }

    public List<InterviewFeedback> getFeedbackByUserId(Long userId) {
        return repository.findByUser_Id(userId);
    }
}
