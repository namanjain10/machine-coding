package org.example.service.impl;

import org.example.dao.UserRepository;
import org.example.model.User;
import org.example.service.UserService;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void registerUser(User user) {

    }

    @Override
    public User getUser(String userId) {
        return null;
    }
}
