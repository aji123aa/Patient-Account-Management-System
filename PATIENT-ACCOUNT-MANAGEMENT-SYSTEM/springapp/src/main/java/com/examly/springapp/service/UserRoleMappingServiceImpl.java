package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {
    @Autowired
    private UserRoleMappingRepo userRoleMappingRepo;

    @Override
    public UserRoleMapping addMapping(UserRoleMapping mapping) {
        return userRoleMappingRepo.save(mapping);
    }

    @Override
    public List<UserRoleMapping> getAllMappings() {
        return userRoleMappingRepo.findAll();
    }

    @Override
    public UserRoleMapping getMappingById(Long id) {
        return userRoleMappingRepo.findById(id).orElse(null);
    }

    @Override
    public UserRoleMapping updateMapping(Long id, UserRoleMapping mapping) {
        if (userRoleMappingRepo.existsById(id)) {
            mapping.setId(id);
            return userRoleMappingRepo.save(mapping);
        }
        return null;
    }

    @Override
    public void deleteMapping(Long id) {
        userRoleMappingRepo.deleteById(id);
    }

    @Override
    public List<UserRoleMapping> getMappingsByUserId(Long userId) {
        return userRoleMappingRepo.findByUserId(userId);
    }

    @Override
    public UserRoleMapping getMappingByUserIdAndRoleId(Long userId, Long roleId) {
        return userRoleMappingRepo.findByUserIdAndRoleId(userId, roleId);
    }
}