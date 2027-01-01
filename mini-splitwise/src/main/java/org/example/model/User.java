package org.example.model;

public class User {
    private final String userId;
    private final String email;
    private final String name;

    public User(String userId,
                String email,
                String name) {
        this.userId = userId;
        this.email = email;
        this.name = name;
    }

    public String getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
}
