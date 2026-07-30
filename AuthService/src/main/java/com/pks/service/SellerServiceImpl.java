package com.pks.service;
import com.pks.common.exception.LoginIdExistException;
import com.pks.dto.request.SellerRegisterRequest;
import com.pks.entity.Seller;
import com.pks.entity.UserTable;
import com.pks.repo.SellerRepository;
import com.pks.repo.UserRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SellerServiceImpl implements SellerService{

    private final SellerRepository sellerRepository;

    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
    private static final Logger log = LoggerFactory.getLogger(SellerServiceImpl.class);

    public SellerServiceImpl(SellerRepository sellerRepository, ModelMapper modelMapper, UserRepository userRepository) {
        this.sellerRepository = sellerRepository;
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
    }

    @Override
    public Optional<String> registerSeller(SellerRegisterRequest sellerRequest) {


        Optional<Seller> sellers = sellerRepository.findByLoginId(sellerRequest.getLoginId());

        if (sellers.isPresent()) {
            throw new LoginIdExistException("LoginId already exists");
        }

        log.info("seller details are{}",sellers);
        Seller sellerEntity=modelMapper.map(sellerRequest,Seller.class);
        UserTable user=new UserTable();
        user.setLoginId(sellerEntity.getLoginId());
        user.setName(sellerEntity.getSellerName());
        user.setEmail(sellerEntity.getSellerEmail());

        Seller seller=sellerRepository.save(sellerEntity);
        userRepository.save(user);
        return Optional.ofNullable(seller.getLoginId());


    }
}
