package com.examly.springapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.Entity.Notification;
import com.examly.springapp.Repository.NotificationRepository;

import java.util.List;
import java.util.Optional;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository repository;

    public Notification saveNotification(Notification notification) {
        return repository.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return repository.findAll();
    }

    public Optional<Notification> getNotificationById(Long id) {
        return repository.findById(id);
    }

    public String deleteNotification(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Notification deleted successfully!";
        } else {
            return "Notification ID not found: " + id;
        }
    }

    public Notification updateNotification(Long id, Notification updatedNotification) {
        return repository.findById(id).map(notif -> {
            notif.setUser(updatedNotification.getUser());
            notif.setTitle(updatedNotification.getTitle());
            notif.setMessage(updatedNotification.getMessage());
            notif.setType(updatedNotification.getType());
            notif.setRelatedEntityType(updatedNotification.getRelatedEntityType());
            notif.setRelatedEntityId(updatedNotification.getRelatedEntityId());
            notif.setIsRead(updatedNotification.getIsRead());
            notif.setReadDate(updatedNotification.getReadDate());
            notif.setDeliveryMethod(updatedNotification.getDeliveryMethod());
            notif.setDeliveryStatus(updatedNotification.getDeliveryStatus());
            return repository.save(notif);
        }).orElse(null);
    }
}
