package com.deliver.task4.model.mapper.impl;

import com.deliver.task4.model.entity.User;
import com.deliver.task4.model.mapper.UserMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UserMapperImpl implements UserMapper {
    private static final  Logger logger = LogManager.getLogger();
    public static final String ID = "id";
    public static final String USERNAME = "username";
    public static final String PASSWORD = "password";
    public static final String LOGIN = "login";

    @Override
    public User map(ResultSet resultSet) throws SQLException {
        User user = new User();
        user.setId(resultSet.getInt(ID));
        user.setUsername(resultSet.getString(USERNAME));
        user.setPassword(resultSet.getString(PASSWORD));
        user.setLogin(resultSet.getString(LOGIN));
        logger.info("User has been successfully created {}", user.getUsername());
        return user;
    }
}
