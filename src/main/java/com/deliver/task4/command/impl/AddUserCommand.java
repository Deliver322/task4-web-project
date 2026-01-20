package com.deliver.task4.command.impl;

import com.deliver.task4.command.Command;
import com.deliver.task4.model.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AddUserCommand implements Command {
    private static final Logger logger = LogManager.getLogger();
    private final UserService userService;

    @Override
    public String execute(HttpServletRequest request) {
        return "";
    }
}
