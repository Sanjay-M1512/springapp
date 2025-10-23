package com.examly.springapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.Entity.Availability;
import com.examly.springapp.Repository.AvailabilityRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AvailabilityService {

    @Autowired
    private AvailabilityRepository repository;

    public Availability saveAvailability(Availability availability) {
        return repository.save(availability);
    }

    public List<Availability> getAllAvailability() {
        return repository.findAll();
    }

    public Optional<Availability> getAvailabilityById(Long id) {
        return repository.findById(id);
    }

    public String deleteAvailability(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Availability deleted successfully!";
        } else {
            return "Availability ID not found: " + id;
        }
    }

    public Availability updateAvailability(Long id, Availability updatedAvailability) {
        return repository.findById(id).map(avail -> {
            avail.setUser(updatedAvailability.getUser());
            avail.setDayOfWeek(updatedAvailability.getDayOfWeek());
            avail.setStartTime(updatedAvailability.getStartTime());
            avail.setEndTime(updatedAvailability.getEndTime());
            avail.setIsAvailable(updatedAvailability.getIsAvailable());
            avail.setEffectiveDate(updatedAvailability.getEffectiveDate());
            avail.setExpiryDate(updatedAvailability.getExpiryDate());
            return repository.save(avail);
        }).orElse(null);
    }
}
