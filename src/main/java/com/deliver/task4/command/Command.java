package com.deliver.task4.command;

import com.deliver.task4.exception.WebException;
import jakarta.servlet.http.HttpServletRequest;

public interface Command {
    String execute(HttpServletRequest request) throws WebException;
    default void refresh(){};
}
