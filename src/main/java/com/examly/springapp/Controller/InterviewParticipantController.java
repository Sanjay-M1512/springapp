package com.examly.springapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.Entity.InterviewParticipant;
import com.examly.springapp.Service.InterviewParticipantService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/participants")
public class InterviewParticipantController {

    @Autowired
    private InterviewParticipantService service;

    @PostMapping("/add")
    public InterviewParticipant addParticipant(@RequestBody InterviewParticipant participant) {
        return service.saveParticipant(participant);
    }

    @GetMapping("/all")
    public List<InterviewParticipant> getAllParticipants() {
        return service.getAllParticipants();
    }

    @GetMapping("/{id}")
    public Optional<InterviewParticipant> getParticipantById(@PathVariable Long id) {
        return service.getParticipantById(id);
    }
    
    @GetMapping("/user/{userId}")
    public List<InterviewParticipant> getParticipantsByUserId(@PathVariable Long userId) {
        return service.getParticipantsByUserId(userId);
    }


    @PutMapping("/update/{id}")
    public InterviewParticipant updateParticipant(@PathVariable Long id, @RequestBody InterviewParticipant participant) {
        return service.updateParticipant(id, participant);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteParticipant(@PathVariable Long id) {
        return service.deleteParticipant(id);
    }
}
