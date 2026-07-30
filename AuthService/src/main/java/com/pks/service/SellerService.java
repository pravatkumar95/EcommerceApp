package com.pks.service;
import com.pks.dto.request.SellerRegisterRequest;
import com.pks.entity.Seller;

import java.util.Optional;

public interface SellerService {

    public abstract Optional<String> registerSeller(SellerRegisterRequest seller);
}
