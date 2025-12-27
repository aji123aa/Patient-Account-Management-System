package com.examly.springapp.controller;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.service.AccountStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class AccountStatusLogController {
    @Autowired
    private AccountStatusLogService accountStatusLogService;

    @PostMapping
    public ResponseEntity<AccountStatusLog> createLog(@RequestBody AccountStatusLog log) {
        AccountStatusLog savedLog = accountStatusLogService.addLog(log);
        return ResponseEntity.ok(savedLog);
    }

    @GetMapping
    public ResponseEntity<List<AccountStatusLog>> getAllLogs() {
        List<AccountStatusLog> logs = accountStatusLogService.getAllLogs();
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountStatusLog> getLogById(@PathVariable Long id) {
        AccountStatusLog log = accountStatusLogService.getLogById(id);
        if (log != null) {
            return ResponseEntity.ok(log);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountStatusLog> updateLog(@PathVariable Long id, @RequestBody AccountStatusLog log) {
        AccountStatusLog updatedLog = accountStatusLogService.updateLog(id, log);
        if (updatedLog != null) {
            return ResponseEntity.ok(updatedLog);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLog(@PathVariable Long id) {
        accountStatusLogService.deleteLog(id);
        return ResponseEntity.ok().build();
    }
}