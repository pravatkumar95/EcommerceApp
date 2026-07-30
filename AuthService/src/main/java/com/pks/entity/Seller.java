package com.pks.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Entity
@Table(name="seller")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String loginId;
    private String sellerName;
    private String sellerAddress;
    private LocalDate sellerValidity;
    private String sellerEmail;
    private String phoneNumber;



//    public void setId() {
//
//        this.id=id;
//    }
//
//    public Long getId() {
//
//        return id;
//    }
//
//    public void setLoginId(String loginId) {
//        this.loginId = loginId;
//    }
//    public String getLoginId() {
//        return loginId;
//    }
//
//    public String getSellerName() {
//        return sellerName;
//    }
//
//    public void setSellerName(String sellerName) {
//        this.sellerName = sellerName;
//    }
//
//    public String getSellerAddress() {
//        return sellerAddress;
//    }
//
//    public void setSellerAddress(String sellerAddress) {
//        this.sellerAddress = sellerAddress;
//    }
//
//    public LocalDate getSellerValidity() {
//        return sellerValidity;
//    }
//
//    public void setSellerValidity(LocalDate sellerValidity) {
//        this.sellerValidity = sellerValidity;
//    }
//
//    public String getSellerEmail() {
//        return sellerEmail;
//    }
//
//    public void setSellerEmail(String sellerEmail) {
//        this.sellerEmail = sellerEmail;
//    }
//
//    public void setPhoneNumber(String phoneNumber){
//        this.phoneNumber=phoneNumber;
//    }
//    public String getPhoneNumber(){
//        return this.phoneNumber;
//    }
}
