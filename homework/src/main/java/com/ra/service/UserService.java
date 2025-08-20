package com.ra.service;

import com.ra.model.User;

import java.util.Optional;

public interface UserService {
    User register(User user);

    Optional<User> login(String username, String password);

    Optional<User> findById(Long id);
}
