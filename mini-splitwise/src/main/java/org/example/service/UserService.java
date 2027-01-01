package org.example.service;

import org.example.model.User;

public interface UserService {

    void registerUser(User user);
    User getUser(String userId);
}
