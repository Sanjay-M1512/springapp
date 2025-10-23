package com.examly.springapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.Entity.AuditLog;
import com.examly.springapp.Service.AuditLogService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/audit-logs")
public class AuditLogController {

    @Autowired
    private AuditLogService service;

    @PostMapping("/add")
    public AuditLog addLog(@RequestBody AuditLog auditLog) {
        return service.saveLog(auditLog);
    }

    @GetMapping("/all")
    public List<AuditLog> getAllLogs() {
        return service.getAllLogs();
    }

    @GetMapping("/{id}")
    public Optional<AuditLog> getLogById(@PathVariable Long id) {
        return service.getLogById(id);
    }

    @PutMapping("/update/{id}")
    public AuditLog updateLog(@PathVariable Long id, @RequestBody AuditLog auditLog) {
        return service.updateLog(id, auditLog);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteLog(@PathVariable Long id) {
        return service.deleteLog(id);
    }
}
