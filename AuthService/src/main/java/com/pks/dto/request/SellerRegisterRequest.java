package com.pks.dto.request;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SellerRegisterRequest {
    private String loginId;
    private String sellerName;
    private String sellerAddress;
    private LocalDate sellerValidity;
    private String sellerEmail;
    private String phoneNumber;



}
