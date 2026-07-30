package com.pks.common.exception;

public class LoginIdExistException extends RuntimeException{

    public LoginIdExistException(String message){
        super(message);
    }

}
