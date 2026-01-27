package com.deliver.task4.command.impl;

import com.deliver.task4.command.Command;
import com.deliver.task4.command.PagePath;
import com.deliver.task4.exception.WebException;
import com.deliver.task4.model.entity.User;
import com.deliver.task4.model.entity.UserRole;
import com.deliver.task4.model.service.UserService;
import com.deliver.task4.model.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AddUserCommand implements Command {
    private static final Logger logger = LogManager.getLogger();
    private final UserService userService;

    public AddUserCommand() {
        this.userService = UserServiceImpl.getInstance();
    }

    @Override
    public String execute(HttpServletRequest request) throws WebException {
        String username = request.getParameter("register_userName");
        String login = request.getParameter("register_login");
        String password = request.getParameter("register_pass");

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setLogin(login);
        newUser.setPassword(password);
        newUser.setRole(UserRole.GUEST);

        UserService userService = UserServiceImpl.getInstance();

        try {
            if (userService.registerUser(newUser)) {
                HttpSession session = request.getSession();
                session.setAttribute("user_name", username);
                return PagePath.REGISTRATION_STATUS_PAGE;
            } else {
                logger.warn("Registration failed for login: {}", login);
                request.setAttribute("register_msg", "Registration Failed");
                return PagePath.REGISTRATION_PAGE;
            }
        } catch (WebException e) {
            logger.error("Error in AddUserCommand while calling service", e);
            throw new WebException(e);
        }
    }
}

