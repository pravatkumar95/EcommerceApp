package com.pks.controller;
import com.pks.constant.BasePathConstant;
import com.pks.dto.request.OrderRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = BasePathConstant.BASE_PATH)
public class OrderController {


    @PostMapping(value=BasePathConstant.CREATE)
    public String createOrder(@RequestBody OrderRequest orderRequest){


    }



}
