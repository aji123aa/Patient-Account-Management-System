package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserAccountServiceImpl implements UserAccountService {
    @Autowired
    private UserAccountRepo userAccountRepo;

    @Override
    public UserAccount addUser(UserAccount user) {
        return userAccountRepo.save(user);
    }

    @Override
    public List<UserAccount> getAllUsers() {
        return userAccountRepo.findAll();
    }

    @Override
    public UserAccount getUserById(Long id) {
        return userAccountRepo.findById(id).orElse(null);
    }

    @Override
    public UserAccount updateUser(Long id, UserAccount user) {
        if (userAccountRepo.existsById(id)) {
            user.setId(id);
            return userAccountRepo.save(user);
        }
        return null;
    }

    @Override
    public void deleteUser(Long id) {
        userAccountRepo.deleteById(id);
    }
}