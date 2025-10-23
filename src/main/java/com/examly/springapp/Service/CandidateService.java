package com.examly.springapp.Service;

import com.examly.springapp.Entity.Candidate;
import com.examly.springapp.Repository.CandidateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public Candidate saveCandidate(Candidate candidate) {
        return candidateRepository.save(candidate);
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public Candidate getCandidateById(Long id) {
        return candidateRepository.findById(id).orElse(null);
    }

    public Candidate updateCandidate(Long id, Candidate updatedCandidate) {
        return candidateRepository.findById(id).map(candidate -> {
            candidate.setFirstName(updatedCandidate.getFirstName());
            candidate.setLastName(updatedCandidate.getLastName());
            candidate.setEmail(updatedCandidate.getEmail());
            candidate.setPhoneNumber(updatedCandidate.getPhoneNumber());
            candidate.setResumeUrl(updatedCandidate.getResumeUrl());
            candidate.setCurrentPosition(updatedCandidate.getCurrentPosition());
            candidate.setCurrentCompany(updatedCandidate.getCurrentCompany());
            candidate.setExperienceYears(updatedCandidate.getExperienceYears());
            candidate.setExpectedSalary(updatedCandidate.getExpectedSalary());
            candidate.setAvailabilityDate(updatedCandidate.getAvailabilityDate());
            candidate.setStatus(updatedCandidate.getStatus());
            candidate.setSource(updatedCandidate.getSource());
            candidate.setUpdatedDate(java.time.LocalDateTime.now());
            return candidateRepository.save(candidate);
        }).orElse(null);
    }

    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }
}
