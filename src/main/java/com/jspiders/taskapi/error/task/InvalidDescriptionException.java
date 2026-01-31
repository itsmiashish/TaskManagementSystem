package com.jspiders.taskapi.error.task;

public class InvalidDescriptionException extends RuntimeException{
    public InvalidDescriptionException(String message)
    {
        super(message);
    }
}
