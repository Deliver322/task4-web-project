package com.deliver.task4.model.mapper;

import com.deliver.task4.model.entity.User;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface UserMapper {
    User map(ResultSet resultSet) throws SQLException;
}
