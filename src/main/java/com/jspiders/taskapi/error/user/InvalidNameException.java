package com.jspiders.taskapi.error.user;

public class InvalidNameException  extends RuntimeException{
    public InvalidNameException(String message)
    {
        super(message);
    }
}
