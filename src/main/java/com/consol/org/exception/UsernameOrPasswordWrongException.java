package com.consol.org.exception;

public class UsernameOrPasswordWrongException extends RuntimeException {

    public UsernameOrPasswordWrongException(String message) {
        super(message);
    }

}