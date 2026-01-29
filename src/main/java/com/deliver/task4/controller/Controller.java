package com.deliver.task4.controller;

import com.deliver.task4.command.Command;
import com.deliver.task4.command.CommandType;
import com.deliver.task4.command.PagePath;
import com.deliver.task4.exception.WebException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

@WebServlet(name = "servlet", urlPatterns = {"/controller", "*.do"})
public class Controller extends HttpServlet {
    private static final Logger logger = LogManager.getLogger();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        executeRequest(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        executeRequest(req, resp);
    }

    private void executeRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        String commandString = req.getParameter("command");
        Command command = CommandType.define(commandString);

        try {
            String page = command.execute(req);

            if (page.startsWith("redirect:")) {
                String redirectPage = page.substring("redirect:".length());
                resp.sendRedirect(req.getContextPath() + redirectPage);
            } else {
                req.getRequestDispatcher(page).forward(req, resp);
            }
        } catch (WebException e) {
            logger.error("Command execution failed", e);
            resp.sendRedirect(req.getContextPath() + PagePath.ERROR_PAGE);
        }
    }
}
