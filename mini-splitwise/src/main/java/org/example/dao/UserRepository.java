package org.example.dao;

import org.example.model.User;

public interface UserRepository {

    void save(User user);
    User get(String userId);
    void update(User user);
}
