package com.examly.springapp.controller;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {
    @Autowired
    private UserRoleMappingService userRoleMappingService;

    @PostMapping
    public ResponseEntity<UserRoleMapping> createMapping(@RequestBody UserRoleMapping mapping) {
        UserRoleMapping savedMapping = userRoleMappingService.addMapping(mapping);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMapping);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAllMappings() {
        List<UserRoleMapping> mappings = userRoleMappingService.getAllMappings();
        return ResponseEntity.ok(mappings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getMappingById(@PathVariable Long id) {
        UserRoleMapping mapping = userRoleMappingService.getMappingById(id);
        if (mapping != null) {
            return ResponseEntity.ok(mapping);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> updateMapping(@PathVariable Long id, @RequestBody UserRoleMapping mapping) {
        UserRoleMapping updatedMapping = userRoleMappingService.updateMapping(id, mapping);
        if (updatedMapping != null) {
            return ResponseEntity.ok(updatedMapping);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapping(@PathVariable Long id) {
        userRoleMappingService.deleteMapping(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getMappingsByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> mappings = userRoleMappingService.getMappingsByUserId(userId);
        if (mappings.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(mappings);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getMappingByUserIdAndRoleId(@PathVariable Long userId, @PathVariable Long roleId) {
        UserRoleMapping mapping = userRoleMappingService.getMappingByUserIdAndRoleId(userId, roleId);
        if (mapping != null) {
            return ResponseEntity.ok(mapping);
        }
        return ResponseEntity.notFound().build(); // Matches 404/No Content expectations
    }
}