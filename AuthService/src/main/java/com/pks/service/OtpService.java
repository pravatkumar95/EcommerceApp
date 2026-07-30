package com.pks.service;

import com.pks.dto.request.SendOTPRequest;
import com.pks.dto.request.VerifyOTPRequest;

public interface OtpService {
    String sendOTP(SendOTPRequest sendOTPRequest);
    String verifyOTP(VerifyOTPRequest verifyOTPRequest);
}
