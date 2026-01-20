package com.deliver.task4.model.dao.impl;

import com.deliver.task4.exception.WebException;
import com.deliver.task4.model.dao.UserDao;
import com.deliver.task4.model.entity.User;
import com.deliver.task4.model.mapper.UserMapper;
import com.deliver.task4.model.mapper.impl.UserMapperImpl;
import com.deliver.task4.model.pool.ConnectionPool;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDaoImpl implements UserDao {
    private static final Logger logger = LogManager.getLogger();
    private static final UserMapper userMapper = new UserMapperImpl();
    public static final String FIND_USERS = "SELECT * FROM users";
    private static UserDaoImpl instance = new UserDaoImpl();

    private UserDaoImpl() {
    }

    public static UserDao getInstance() {
        return instance;
    }

    @Override
    public List<User> findUsers() throws WebException {
        Connection connection = ConnectionPool.getInstance().getConnection();
        List<User> users = new ArrayList<>();

        try (PreparedStatement preparedStatement = connection.prepareStatement(FIND_USERS);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                User user = userMapper.map(resultSet);
                users.add(user);
            }
        } catch (SQLException e) {
            logger.error("Exception on finding users");
            throw new WebException("Exception on finding users", e);
        }
        return users;
    }

    @Override
    public Optional<User> findUserById(int id) throws WebException {
        return Optional.empty();
    }

    @Override
    public Optional<User> findUserByUsername(String username) throws WebException {
        return Optional.empty();
    }

    @Override
    public boolean updateUser(User user) throws WebException {
        return false;
    }

    @Override
    public boolean createUser(int id) throws WebException {
        return false;
    }
}
