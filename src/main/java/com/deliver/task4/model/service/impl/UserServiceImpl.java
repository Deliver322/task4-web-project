package com.deliver.task4.model.service.impl;

import com.deliver.task4.model.service.UserService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UserServiceImpl implements UserService {
    private static final Logger logger = LogManager.getLogger();
    private static UserService instance = new UserServiceImpl();

    private UserServiceImpl() {}

    public static UserService getInstance() {
        return instance;
    }




}
