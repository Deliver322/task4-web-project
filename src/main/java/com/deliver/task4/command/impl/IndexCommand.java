package com.deliver.task4.command.impl;

import com.deliver.task4.command.Command;
import com.deliver.task4.exception.WebException;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static com.deliver.task4.command.PagePath.INDEX_PAGE;
import static com.deliver.task4.command.RequestAttribute.CURRENT_PAGE;

public class IndexCommand implements Command {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public String execute(HttpServletRequest request) throws WebException {
        request.getSession().setAttribute(CURRENT_PAGE, INDEX_PAGE);
        logger.debug("Redirect to the index page");
        return INDEX_PAGE;
    }
}
