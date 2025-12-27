package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;
import java.util.List;

public interface UserAccountService {
    UserAccount addUser(UserAccount user);
    List<UserAccount> getAllUsers();
    UserAccount getUserById(Long id);
    UserAccount updateUser(Long id, UserAccount user);
    void deleteUser(Long id);
}