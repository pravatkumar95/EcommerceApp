package com.pks.service.impl;

import com.pks.dto.request.OrderRequest;
import com.pks.entity.Order;
import com.pks.enums.OrderStatus;
import com.pks.repo.OrderRepo;
import com.pks.service.IOrderService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;

@Service
public class OrderServiceImpl implements IOrderService {

    private final OrderRepo orderRepo;

    private final ModelMapper modelMapper;
    private final WebClient webClient;

    public OrderServiceImpl(OrderRepo orderRepo, ModelMapper modelMapper, WebClient webClient) {
        this.orderRepo = orderRepo;
        this.modelMapper = modelMapper;
        this.webClient = webClient;
    }

    @Override
    public String createOrder(OrderRequest orderRequest) {
        Long productId=orderRequest.getProductId();
        Integer quantity=orderRequest.getQuantity();
        Order order1=null;

        Boolean isPresent=webClient.get().uri("http://localhost:9091/inventory/check?productId="
                +productId+"&quantity="+quantity)
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();
        Order order=modelMapper.map(orderRequest, Order.class);
        if(Boolean.TRUE.equals(isPresent)){

            order.setStatus(OrderStatus.SUCCESS);
            order.setCreatedOn(LocalDateTime.now());
            order.setMessage("order placed succesfully");
            order1=orderRepo.save(order);

        }else{
            order.setStatus(OrderStatus.FAILED);
            order.setCreatedOn(LocalDateTime.now());
            order.setMessage("Order is Failed");
            order1=orderRepo.save(order);

        }


        return null;
    }

    @Override
    public String updateOrder(OrderRequest orderRequest) {
        return null;
    }

    @Override
    public String deleteOrder(OrderRequest orderRequest) {
        return null;
    }
}
