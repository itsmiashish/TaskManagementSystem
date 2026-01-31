package com.jspiders.taskapi.error.task;

public class InvalidTitleException extends RuntimeException{
    public InvalidTitleException(String message)
    {
        super(message);
    }
}
