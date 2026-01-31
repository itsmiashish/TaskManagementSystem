package com.jspiders.taskapi.error.user;

public class InvalidPasswordException extends RuntimeException{

    public InvalidPasswordException(String message)
    {
        super(message);
    }
}
