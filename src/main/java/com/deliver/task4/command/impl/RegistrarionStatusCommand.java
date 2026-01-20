package com.deliver.task4.command.impl;

import com.deliver.task4.command.Command;
import com.deliver.task4.exception.WebException;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static com.deliver.task4.command.PagePath.REGISTRATION_PAGE;
import static com.deliver.task4.command.RequestAttribute.CURRENT_PAGE;
import static com.deliver.task4.command.RequestAttribute.REGISTRATION_STATUS;

public class RegistrarionStatusCommand implements Command {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public String execute(HttpServletRequest request) throws WebException {
        String registrationStatus = request.getParameter(REGISTRATION_STATUS);
        if (registrationStatus == null) {
            registrationStatus = "";
        }
        request.getSession().setAttribute(REGISTRATION_STATUS, registrationStatus);
        logger.debug("Registration status completed");
        request.getSession().setAttribute(CURRENT_PAGE, REGISTRATION_PAGE);
        return REGISTRATION_PAGE;
    }
}
