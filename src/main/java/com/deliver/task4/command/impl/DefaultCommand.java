package com.deliver.task4.command.impl;

import com.deliver.task4.command.Command;
import com.deliver.task4.exception.WebException;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.LogManager;

public class DefaultCommand implements Command {
    private static final String INDEX_PAGE = "index.jsp";

    @Override
    public String execute(HttpServletRequest request){
        return INDEX_PAGE;
    }
}
