package com.deliver.task4.exception;

public class WebException extends Exception {

    public WebException() {}

    public WebException(String message) {
        super(message);
    }

    public WebException(String message, Throwable cause) {
        super(message, cause);
    }

    public WebException(Throwable cause) {
        super(cause);
    }
}
