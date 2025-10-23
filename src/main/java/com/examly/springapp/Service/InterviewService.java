package com.examly.springapp.Service;

import com.examly.springapp.model.Interview;
import com.examly.springapp.Repository.InterviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class InterviewService {

    @Autowired
    private InterviewRepository interviewRepository;
    
    public Interview saveInterview(Interview interview) {
        return interviewRepository.save(interview);
    }

    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    public List<Interview> getInterviewsByUserId(Long userId) {
        return interviewRepository.findByUser_Id(userId);
    }

    public List<Interview> getByInterviewerName(String name) {
        return interviewRepository.findByInterviewerNameIgnoreCase(name);
    }

    public Interview updateInterviewStatus(Long id, String status) {
        Interview interview = interviewRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Interview not found with ID: " + id));

        interview.setStatus(status);
        return interviewRepository.save(interview);
    }
}
