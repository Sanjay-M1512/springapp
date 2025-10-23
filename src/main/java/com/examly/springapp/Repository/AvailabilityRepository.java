package com.examly.springapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.Entity.Availability;

@Repository
public interface AvailabilityRepository extends JpaRepository<Availability, Long> {
}
