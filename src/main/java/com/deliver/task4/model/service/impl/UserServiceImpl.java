package com.deliver.task4.model.service.impl;

import com.deliver.task4.exception.WebException;
import com.deliver.task4.model.dao.UserDao;
import com.deliver.task4.model.dao.impl.UserDaoImpl;
import com.deliver.task4.model.entity.User;
import com.deliver.task4.model.service.UserService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Optional;

public class UserServiceImpl implements UserService {
    private static final Logger logger = LogManager.getLogger();
    private static UserService instance = new UserServiceImpl();

    private UserServiceImpl() {
    }

    public static UserService getInstance() {
        return instance;
    }

    @Override
    public boolean auth(String userName, String password) throws WebException {
        UserDao userDao = UserDaoImpl.getInstance();
        Optional<User> userOptional = Optional.empty();
        boolean result = false;

        try {
            userOptional = userDao.findUserByUsername(userName);
        } catch (WebException e) {
            logger.error("Username not found, failed to authenticate");
            throw new WebException("Username not found, failed to authenticate");
        }

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            String userPassword = user.getPassword();
            if (userPassword.equals(password)) {
                result = true;
            }
        }
        logger.info(result ? "Success on authenticated" : "Failed on authenticated, check your username/password");
        return result;
    }

    @Override
    public boolean registerUser(User newUser) throws WebException {
        if (newUser == null || newUser.getUsername() == null || newUser.getPassword() == null || newUser.getLogin() == null) {
            return false;
        }

        UserDao userDao = UserDaoImpl.getInstance();
        if (userDao.findUserByLogin(newUser.getLogin()).isPresent()) {
            logger.warn("Registration failed: login {} already exists", newUser.getLogin());
            return false;
        }
        return userDao.createUser(newUser);
    }
}
