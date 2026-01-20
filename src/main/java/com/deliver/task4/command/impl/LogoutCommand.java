package com.deliver.task4.command.impl;

import com.deliver.task4.command.Command;
import com.deliver.task4.command.PagePath;
import com.deliver.task4.exception.WebException;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static com.deliver.task4.command.PagePath.INDEX_PAGE;

public class LogoutCommand implements Command {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public String execute(HttpServletRequest request){
        request.getSession().invalidate();
        logger.info("User has been logout");
        return INDEX_PAGE;
    }

}
