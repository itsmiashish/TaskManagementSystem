package com.jspiders.taskapi.error.user;

public class InvalidEmailException extends RuntimeException{
    public InvalidEmailException(String message)
    {
        super(message);
    }
}
