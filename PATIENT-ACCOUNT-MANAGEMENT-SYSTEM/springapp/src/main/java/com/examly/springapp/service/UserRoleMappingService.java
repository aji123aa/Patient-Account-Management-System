package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import java.util.List;

public interface UserRoleMappingService {
    UserRoleMapping addMapping(UserRoleMapping mapping);
    List<UserRoleMapping> getAllMappings();
    UserRoleMapping getMappingById(Long id);
    UserRoleMapping updateMapping(Long id, UserRoleMapping mapping);
    void deleteMapping(Long id);
    List<UserRoleMapping> getMappingsByUserId(Long userId);
    UserRoleMapping getMappingByUserIdAndRoleId(Long userId, Long roleId);
}