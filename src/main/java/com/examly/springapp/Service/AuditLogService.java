package com.examly.springapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.Entity.AuditLog;
import com.examly.springapp.Repository.AuditLogRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AuditLogService {

    @Autowired
    private AuditLogRepository repository;

    public AuditLog saveLog(AuditLog auditLog) {
        return repository.save(auditLog);
    }

    public List<AuditLog> getAllLogs() {
        return repository.findAll();
    }

    public Optional<AuditLog> getLogById(Long id) {
        return repository.findById(id);
    }

    public String deleteLog(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Audit log deleted successfully!";
        } else {
            return "Audit log ID not found: " + id;
        }
    }

    public AuditLog updateLog(Long id, AuditLog updatedLog) {
        return repository.findById(id).map(log -> {
            log.setUser(updatedLog.getUser());
            log.setAction(updatedLog.getAction());
            log.setEntityType(updatedLog.getEntityType());
            log.setEntityId(updatedLog.getEntityId());
            log.setOldValues(updatedLog.getOldValues());
            log.setNewValues(updatedLog.getNewValues());
            log.setIpAddress(updatedLog.getIpAddress());
            log.setUserAgent(updatedLog.getUserAgent());
            log.setTimestamp(updatedLog.getTimestamp());
            return repository.save(log);
        }).orElse(null);
    }
}
