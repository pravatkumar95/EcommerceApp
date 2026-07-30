package com.pks.common.exception;


import com.pks.common.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LoginIdExistException.class)
    public ResponseEntity<ApiResponse<?>> loginIdAlreadyPresent(LoginIdExistException e){

        ApiResponse apiResponse =   new  ApiResponse(false,"Login Id already Exist",e.getMessage());

        return new ResponseEntity(apiResponse,HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<?>> handleRuntimeException(RuntimeException e) {

        ApiResponse<?> apiResponse =
                new ApiResponse<>(false, "Something went wrong", e.getMessage());

        return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(InvalidOtpException.class)
    public ResponseEntity<ApiResponse<?>>  invalidOtp(InvalidOtpException e){

        ApiResponse apiResponse =   new  ApiResponse(false,"Invalid OTP",e.getMessage());

        return new ResponseEntity(apiResponse,HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(OtpExpired.class)
    public ResponseEntity<ApiResponse<?>>  otpExpired(OtpExpired e){

        ApiResponse apiResponse =   new  ApiResponse(false,"OTP Expired",e.getMessage());

        return new ResponseEntity(apiResponse,HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(OtpMaximuMAttemptReached.class)
    public ResponseEntity<ApiResponse<?>>  maximumAttemptReached(OtpMaximuMAttemptReached e){

        ApiResponse apiResponse =   new  ApiResponse(false,"Maximum attempt reached",e.getMessage());

        return new ResponseEntity(apiResponse,HttpStatus.BAD_REQUEST);

    }
}
