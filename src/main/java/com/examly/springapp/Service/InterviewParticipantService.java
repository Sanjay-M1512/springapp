package com.examly.springapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.Entity.InterviewParticipant;
import com.examly.springapp.Repository.InterviewParticipantRepository;

import java.util.List;
import java.util.Optional;

@Service
public class InterviewParticipantService {

    @Autowired
    private InterviewParticipantRepository repository;

    public InterviewParticipant saveParticipant(InterviewParticipant participant) {
        return repository.save(participant);
    }

    public List<InterviewParticipant> getAllParticipants() {
        return repository.findAll();
    }

    public Optional<InterviewParticipant> getParticipantById(Long id) {
        return repository.findById(id);
    }

    public List<InterviewParticipant> getParticipantsByUserId(Long userId) {
        return repository.findByUser_Id(userId);
    }


    public String deleteParticipant(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Participant deleted successfully!";
        } else {
            return "Participant ID not found: " + id;
        }
    }

    public InterviewParticipant updateParticipant(Long id, InterviewParticipant updatedParticipant) {
        return repository.findById(id).map(participant -> {
            participant.setInterview(updatedParticipant.getInterview());
            participant.setUser(updatedParticipant.getUser());
            participant.setRole(updatedParticipant.getRole());
            participant.setIsRequired(updatedParticipant.getIsRequired());
            participant.setAttendanceStatus(updatedParticipant.getAttendanceStatus());
            return repository.save(participant);
        }).orElse(null);
    }
}
