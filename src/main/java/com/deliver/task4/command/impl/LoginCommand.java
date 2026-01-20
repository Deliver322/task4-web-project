package com.deliver.task4.command.impl;

import com.deliver.task4.command.Command;
import com.deliver.task4.exception.WebException;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static com.deliver.task4.command.PagePath.LOGIN_PAGE;

public class LoginCommand implements Command {
    public static final Logger logger = LogManager.getLogger();
    @Override
    public String execute(HttpServletRequest request) throws WebException {
        logger.info("Logging executed");
        return LOGIN_PAGE;
    }

}
