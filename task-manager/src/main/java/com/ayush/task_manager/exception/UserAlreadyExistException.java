package com.ayush.task_manager.exception;

public class UserAlreadyExistException extends RuntimeException {
    public UserAlreadyExistException (String message){
        super(message);
    }
}
