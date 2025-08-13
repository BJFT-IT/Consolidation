package com.consol.org.exception;

public class NotExistentAccountException extends RuntimeException {

    public NotExistentAccountException(String message) {
        super(message);
    }

}
