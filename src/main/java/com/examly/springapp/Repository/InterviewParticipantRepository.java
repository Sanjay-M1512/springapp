package com.examly.springapp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.Entity.InterviewParticipant;

@Repository
public interface InterviewParticipantRepository extends JpaRepository<InterviewParticipant, Long> {
    List<InterviewParticipant> findByUser_Id(Long userId);

}
