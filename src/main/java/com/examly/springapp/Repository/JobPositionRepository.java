package com.examly.springapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.Entity.JobPosition;

@Repository
public interface JobPositionRepository extends JpaRepository<JobPosition, Long> {
}
