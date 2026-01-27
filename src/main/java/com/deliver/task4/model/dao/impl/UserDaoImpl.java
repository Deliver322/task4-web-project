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
    private static final String FIND_USERS = "SELECT * FROM users";
    private static final String FIND_USER = "SELECT * FROM users WHERE user_email = ?";
    private static final String FIND_BY_ID = "SELECT * FROM users WHERE user_id = ?";
    private static final String CREATE_USER = "INSERT INTO users (user_name, user_email, user_password, user_role) VALUES (?, ?, ?, ?)";
    private static final String UPDATE_USER = "UPDATE users SET login = ?, user_password = ?, phone_number = ?, loyalty_points = ?, user_role = ?, user_status = ? WHERE user_id = ?";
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
    public Optional<User> findUserByLogin(String login) throws WebException {
        Connection connection = ConnectionPool.getInstance().getConnection();

        try (PreparedStatement preparedStatement = connection.prepareStatement(FIND_USER)) {
            preparedStatement.setString(1, login);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(userMapper.map(resultSet));
                }
            }
        } catch (SQLException e) {
            logger.error("Exception in findUserByLogin", e);
            throw new WebException("Exception in findUserByLogin");
        } finally {
            ConnectionPool.getInstance().releaseConnection(connection);
        }
        return Optional.empty();
    }

    @Override
    public Optional<User> findUserById(int id) throws WebException {

        try (Connection connection = ConnectionPool.getInstance().getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(FIND_BY_ID);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            User user = null;

            if (resultSet.next()) {
                UserMapper userMapper = new UserMapperImpl();
                user = userMapper.map(resultSet);
                logger.debug("User found by ID {}.", id);
            }
            return Optional.ofNullable(user);
        } catch (SQLException e) {
            logger.error("Error finding user by ID {}: {}.", id, e.getMessage());
            throw new WebException(e);
        }
    }

    @Override
    public Optional<User> findUserByUsername(String username) throws WebException {
        return Optional.empty();
    }

    @Override
    public boolean updateUser(User user) throws WebException {
        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_USER);) {

            preparedStatement.setString(1, user.getLogin());
            preparedStatement.setString(2, user.getPassword());
            preparedStatement.setString(3, user.getRole().toString());
            preparedStatement.setString(4, user.getUsername());
            preparedStatement.setInt(5, user.getId());

            int rowsUpdated = preparedStatement.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            logger.error("Error updating user.");
            throw new WebException(e);
        }
    }

    @Override
    public boolean createUser(User user) throws WebException {

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(CREATE_USER)) {
            logger.info("Started creating user {}. ", user.getUsername());

            preparedStatement.setString(1, user.getUsername());
            preparedStatement.setString(2, user.getLogin());
            preparedStatement.setString(3, user.getPassword());
            preparedStatement.setString(4, user.getRole().toString());
            int userCreateResult = preparedStatement.executeUpdate();

            boolean result = userCreateResult > 0;
            logger.info(result ? "User has been created" : "Failed to create user");
            return result;
        } catch (SQLException e) {
            logger.error("Exception while creating User", e);
            throw new WebException("Exception while creating User");
        }
    }
}
