package com.deliver.task4.command.impl;

import com.deliver.task4.command.Command;

import com.deliver.task4.exception.WebException;
import com.deliver.task4.util.LocaleManager;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static com.deliver.task4.command.PagePath.INDEX_PAGE;
import static com.deliver.task4.command.RequestAttribute.CURRENT_PAGE;
import static com.deliver.task4.command.RequestParameter.LANGUAGE;


public class LanguageCommand implements Command {
    private static final Logger logger =  LogManager.getLogger(LanguageCommand.class);

    @Override
    public String execute(HttpServletRequest request) throws WebException {
        String selectedLanguage = request.getParameter(LANGUAGE);
        request.getSession().setAttribute(LANGUAGE, selectedLanguage);
        logger.atDebug().log("change of language {}", selectedLanguage);
        LocaleManager.setLocale(selectedLanguage);
        String currentPage = (String) request.getSession().getAttribute(CURRENT_PAGE);
        if (currentPage == null) {
            currentPage = INDEX_PAGE;
        }
        return currentPage;
    }
}
