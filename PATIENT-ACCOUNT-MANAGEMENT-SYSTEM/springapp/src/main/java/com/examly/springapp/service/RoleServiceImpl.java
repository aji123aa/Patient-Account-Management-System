package com.examly.springapp.service;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleRepo roleRepo;

    @Override
    public Role addRole(Role role) {
        return roleRepo.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepo.findAll();
    }

    @Override
    public Page<Role> getAllRoles(Pageable pageable) {
        return roleRepo.findAll(pageable);
    }

    @Override
    public Role getRoleById(Long id) {
        return roleRepo.findById(id).orElse(null);
    }

    @Override
    public Role updateRole(Long id, Role role) {
        if (roleRepo.existsById(id)) {
            role.setId(id);
            return roleRepo.save(role);
        }
        return null;
    }

    @Override
    public void deleteRole(Long id) {
        roleRepo.deleteById(id);
    }
}