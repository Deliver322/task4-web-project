package com.deliver.task4.command.impl;

import com.deliver.task4.command.Command;
import com.deliver.task4.command.RequestParameter;
import com.deliver.task4.exception.WebException;
import com.deliver.task4.model.entity.User;
import com.deliver.task4.model.entity.UserRole;
import com.deliver.task4.model.service.UserService;
import com.deliver.task4.model.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static com.deliver.task4.command.PagePath.REGISTRATION_PAGE;
import static com.deliver.task4.command.PagePath.REGISTRATION_STATUS_PAGE;
import static com.deliver.task4.command.RequestParameter.*;

public class RegistrationCommand implements Command {
    private static final Logger logger = LogManager.getLogger();
    private final UserService userService;

    public RegistrationCommand() {
        this.userService = UserServiceImpl.getInstance();
    }

    @Override
    public String execute(HttpServletRequest request) throws WebException {
        logger.info("Starting Registration Command");

        String username = request.getParameter(USERNAME);
        String password = request.getParameter(PASSWORD);
        String login = request.getParameter(LOGIN);
        String email = request.getParameter(EMAIL);

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setLogin(login);
        user.setRole(UserRole.CLIENT);

        try {
            if (userService.registerUser(user)) {
                logger.info("User {} registered successfully", username);

                HttpSession session = request.getSession();
                session.setAttribute("user_name", username);

                return REGISTRATION_STATUS_PAGE;
            } else {
                logger.warn("Registration failed for user: {}", username);
                request.setAttribute("registration_msg", "Failed to create user");
                return REGISTRATION_PAGE;
            }
        } catch (WebException e) {
            logger.error("Error during registration process", e);
            throw new WebException("Error during registration process", e);
        }
    }
}
