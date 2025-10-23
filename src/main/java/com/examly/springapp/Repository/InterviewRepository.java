package com.examly.springapp.Repository;

import com.examly.springapp.model.Interview;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InterviewRepository extends JpaRepository<Interview, Long> {
    List<Interview> findByUser_Id(Long userId);
    List<Interview> findByInterviewerNameIgnoreCase(String interviewerName);
}
