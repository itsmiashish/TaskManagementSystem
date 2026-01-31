package com.jspiders.taskapi.error.user;

public class InvalidMobileException extends RuntimeException{
    public InvalidMobileException(String message)
    {
        super(message);
    }
}
