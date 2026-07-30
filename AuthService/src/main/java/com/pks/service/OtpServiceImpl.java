package com.pks.service;
import com.pks.common.exception.InvalidOtpException;
import com.pks.common.exception.OtpExpired;
import com.pks.common.exception.OtpMaximuMAttemptReached;
import com.pks.dto.request.SendOTPRequest;
import com.pks.dto.request.VerifyOTPRequest;
import com.pks.entity.OtpDetails;
import com.pks.entity.UserTable;
import com.pks.repo.OtpRepository;
import com.pks.repo.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;
@Service
@Slf4j
public class OtpServiceImpl implements OtpService{

    private OtpRepository otpRepository;
    private UserRepository userRepository;

    @Value("${otp.attempt}")
    private String attempt;

    public OtpServiceImpl(OtpRepository otpRepository,UserRepository userRepository){
        this.otpRepository=otpRepository;
        this.userRepository=userRepository;

    }
    @Override
    public String sendOTP(SendOTPRequest sendOTPRequest) {

        UserTable userDetail= userRepository.findByLoginId(sendOTPRequest.getLoginId()).orElseThrow(()-> new RuntimeException("LoginId Does not exist"));

        Optional<OtpDetails> otp = otpRepository.findLatestOtpDetails(sendOTPRequest.getLoginId());
        String message="";

        if(otp.isPresent() && otp.get().isVerified() && otp.get().getExpiryTime().isAfter(LocalDateTime.now())){
            log.info("otp already sent");
            message="OTP already sent. Please wait before requesting another OTP.";

        }
        else{

           String generateOTP= generateOTP();
           System.out.println("otp is: "+generateOTP);
           OtpDetails otpDetails=new OtpDetails();
           otpDetails.setLoginId(sendOTPRequest.getLoginId());
           otpDetails.setAttempt(0);
           otpDetails.setVerified(false);
           otpDetails.setExpiryTime(LocalDateTime.now().plusMinutes(5));
           otpDetails.setOtp(generateOTP);
           otpRepository.save(otpDetails);
           message="Otp Sent Succesfully";

        }
        log.info("User Details {}",userDetail);
        return message;

    }

    @Override
    public String verifyOTP(VerifyOTPRequest verifyOTPRequest) {

        OtpDetails otp = otpRepository.findLatestOtpDetails(verifyOTPRequest.getLoginId()).orElseThrow(()->new RuntimeException("Invalid Login Id"));

       int maxAttempt= Integer.parseInt(attempt);

        if(!LocalDateTime.now().isBefore(otp.getExpiryTime())){
            throw new OtpExpired("Otp is Expired please retry");

        }
        if(otp.getAttempt()>=maxAttempt){
            throw new OtpMaximuMAttemptReached("Maximum attempt time reached");
        }

        if(verifyOTPRequest.getOtp().equals(otp.getOtp())){

            otp.setAttempt(otp.getAttempt()+1);
            otp.setVerified(true);
            otpRepository.save(otp);
        }else{
            throw new InvalidOtpException("Invalid OTP");
        }
        return "User Verified Successfully";
    }

    private  String generateOTP(){
          final SecureRandom random = new SecureRandom();


            int otp = 100000 + random.nextInt(900000);
            return String.valueOf(otp);

    }
}
