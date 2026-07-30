package com.pks.common.exception;

public class OtpMaximuMAttemptReached extends RuntimeException{
    public OtpMaximuMAttemptReached(String message){
        super(message);
    }
}
