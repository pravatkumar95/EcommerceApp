package com.pks.common.exception;

public class OtpExpired extends RuntimeException{
    public OtpExpired(String message){
        super(message);

    }
}
