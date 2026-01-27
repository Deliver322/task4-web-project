package com.deliver.task4.model.dao;

import com.deliver.task4.exception.WebException;
import com.deliver.task4.model.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserDao{
    List<User> findUsers() throws WebException;
    Optional<User> findUserById(int id) throws WebException;
    Optional<User> findUserByUsername(String username) throws WebException;
    Optional<User> findUserByLogin(String login) throws WebException;
    boolean updateUser(User user) throws WebException;
    boolean createUser(User user) throws WebException;
}
