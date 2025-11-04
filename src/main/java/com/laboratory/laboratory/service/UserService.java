package com.laboratory.laboratory.service;

import com.laboratory.laboratory.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);
    User updateUser(Long id, User user);
    void deleteUserById(Long id);
    List<User> getAllUsers();
    Optional<User> findUserById(Long id);
}
