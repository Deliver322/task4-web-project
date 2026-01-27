package com.deliver.task4.model.service;

import com.deliver.task4.exception.WebException;
import com.deliver.task4.model.entity.User;

public interface UserService {

    boolean registerUser(User user) throws WebException;
    boolean auth(String login, String password) throws WebException;

}
