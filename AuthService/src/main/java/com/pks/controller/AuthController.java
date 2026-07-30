package com.pks.controller;
import com.pks.common.ApiResponse;
import com.pks.dto.request.SellerRegisterRequest;
import com.pks.dto.request.SendOTPRequest;
import com.pks.dto.request.VerifyOTPRequest;
import com.pks.service.OtpService;
import com.pks.service.SellerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Optional;
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final SellerService sellerService;
    private final OtpService otpService;
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    public AuthController(SellerService sellerService, OtpService otpService) {
        this.sellerService = sellerService;
        this.otpService = otpService;
    }


    @PostMapping("/register")  // conversion json to java object is by jackson library usin MappingJackson2HttpMessageConverter
    public ResponseEntity<ApiResponse<String>> userRegister(@RequestBody SellerRegisterRequest sellerRegisterRequest){

        logger.info("SellerRequest is {}",sellerRegisterRequest);
        Optional<String> optionalLoginId=sellerService.registerSeller(sellerRegisterRequest);


       ApiResponse<String> apiResponse=new ApiResponse(true,"user register successfully",optionalLoginId.orElse("null"));

       return ResponseEntity.ok(apiResponse);


    }

    @PostMapping("/sendOtp")
    public  ResponseEntity<String> sendOTP(@RequestBody SendOTPRequest sendOTPRequest){

       String message =otpService.sendOTP(sendOTPRequest);
       return new ResponseEntity<>(message,HttpStatus.OK);
    }
    @PostMapping("/verifyOtp")
    public  ResponseEntity<String> verifyOTP(@RequestBody VerifyOTPRequest verifyOTPRequest){

        String message =otpService.verifyOTP(verifyOTPRequest);
        return new ResponseEntity<>(message,HttpStatus.OK);
    }


}
