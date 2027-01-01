package org.example.dao.impl;

import org.example.dao.UserRepository;
import org.example.model.User;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUserRepository implements UserRepository {

    private Map<String, User> users = new ConcurrentHashMap<>();

    @Override
    public void save(User user) {

    }

    @Override
    public User get(String userId) {
        return null;
    }

    @Override
    public void update(User user) {

    }
}
