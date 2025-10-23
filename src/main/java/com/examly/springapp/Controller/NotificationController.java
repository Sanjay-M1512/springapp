package com.examly.springapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.Entity.Notification;
import com.examly.springapp.Service.NotificationService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService service;

    @PostMapping("/add")
    public Notification addNotification(@RequestBody Notification notification) {
        return service.saveNotification(notification);
    }

    @GetMapping("/all")
    public List<Notification> getAllNotifications() {
        return service.getAllNotifications();
    }

    @GetMapping("/{id}")
    public Optional<Notification> getNotificationById(@PathVariable Long id) {
        return service.getNotificationById(id);
    }

    @PutMapping("/update/{id}")
    public Notification updateNotification(@PathVariable Long id, @RequestBody Notification notification) {
        return service.updateNotification(id, notification);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteNotification(@PathVariable Long id) {
        return service.deleteNotification(id);
    }
}
