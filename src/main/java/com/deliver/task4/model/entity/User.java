package com.deliver.task4.model.entity;

import java.util.StringJoiner;

public class User {
    private String username;
    private String password;
    private String login;
    private UserRole role;
    private int id;
    private boolean isActive;

    public User() {}

    public User(String username, String password, String login) {
        this.username = username;
        this.password = password;
        this.login = login;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isActive() {
        return isActive;
    }

    public UserRole getRole() {
        return role;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public void setLogin(String login) {
        this.login = login;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return isActive == user.isActive
                && username.equals(user.username)
                && password.equals(user.password)
                && login.equals(user.login)
                && role == user.role;
    }

    @Override
    public int hashCode() {
        int result = username.hashCode();
        result = 31 * result + password.hashCode();
        result = 31 * result + login.hashCode();
        result = 31 * result + role.hashCode();
        result = 31 * result + Boolean.hashCode(isActive);
        return result;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", User.class.getSimpleName() + "[", "]")
                .add("username='" + username + "'")
                .add("password='" + password + "'")
                .add("lastName='" + login + "'")
                .add("role=" + role)
                .add("isActive=" + isActive)
                .toString();
    }
}
