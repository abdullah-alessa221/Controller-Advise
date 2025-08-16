package com.example.exercise_controlleradvise.Api;

public class ApiException extends RuntimeException{
    public ApiException(String message){
        super(message);
    }
}
