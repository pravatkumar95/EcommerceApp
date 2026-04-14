package com.pks.dto.request;
import java.time.LocalDate;
public class SellerRegisterRequest {
    private String loginId;
    private String sellerName;
    private String sellerAddress;
    private LocalDate sellerValidity;
    private String sellerEmail;

    public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String sellerName) {
        this.sellerName = sellerName;
    }

    public String getSellerAddress() {
        return sellerAddress;
    }

    public void setSellerAddress(String sellerAddress) {
        this.sellerAddress = sellerAddress;
    }

    public LocalDate getSellerValidity() {
        return sellerValidity;
    }

    public void setSellerValidity(LocalDate sellerValidity) {
        this.sellerValidity = sellerValidity;
    }

    public String getSellerEmail() {
        return sellerEmail;
    }

    public void setSellerEmail(String sellerEmail) {
        this.sellerEmail = sellerEmail;
    }

}
