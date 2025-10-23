package com.examly.springapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.Entity.Availability;
import com.examly.springapp.Service.AvailabilityService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/availability")
public class AvailabilityController {

    @Autowired
    private AvailabilityService service;

    @PostMapping("/add")
    public Availability addAvailability(@RequestBody Availability availability) {
        return service.saveAvailability(availability);
    }

    @GetMapping("/all")
    public List<Availability> getAllAvailability() {
        return service.getAllAvailability();
    }

    @GetMapping("/{id}")
    public Optional<Availability> getAvailabilityById(@PathVariable Long id) {
        return service.getAvailabilityById(id);
    }

    @PutMapping("/update/{id}")
    public Availability updateAvailability(@PathVariable Long id, @RequestBody Availability availability) {
        return service.updateAvailability(id, availability);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteAvailability(@PathVariable Long id) {
        return service.deleteAvailability(id);
    }
}
