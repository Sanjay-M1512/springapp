package com.examly.springapp.Controller;

import com.examly.springapp.model.Interview;
import com.examly.springapp.Service.InterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    // ➕ Add Interview
    @PostMapping("/add")
    public Interview addInterview(@RequestBody Interview interview) {
        return interviewService.saveInterview(interview);
    }

    // 📋 Get all interviews
    @GetMapping("/list")
    public List<Interview> getAllInterviews() {
        return interviewService.getAllInterviews();
    }

    // 👤 Get interviews by user
    @GetMapping("/{userId}")
    public List<Interview> getInterviewsByUser(@PathVariable Long userId) {
        return interviewService.getInterviewsByUserId(userId);
    }

    // 🔍 Get interviews by interviewer name
    @GetMapping("/interviewer/{name}")
    public List<Interview> getByInterviewerName(@PathVariable String name) {
        return interviewService.getByInterviewerName(name);
    }

    // 🕓 Update interview status
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateInterviewStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> requestBody) {
        try {
            String status = requestBody.get("status");
            if (status == null || status.isEmpty()) {
                return ResponseEntity.badRequest().body("Status value is required");
            }

            Interview updatedInterview = interviewService.updateInterviewStatus(id, status);
            return ResponseEntity.ok(updatedInterview);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Interview with ID " + id + " not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating interview status: " + e.getMessage());
        }
    }

    // 🕕 Get predefined time slots
    @GetMapping("/time-slots")
    public List<String> getTimeSlots() {
        return List.of(
            "09:30 - 10:00",
            "10:30 - 11:00",
            "11:00 - 11:30",
            "02:00 - 02:30",
            "03:30 - 04:00"
        );
    }
}
