package com.pks.service;
import com.pks.dto.request.OrderRequest;

public interface IOrderService {

    String createOrder(OrderRequest orderRequest);
    String updateOrder(OrderRequest orderRequest);
    String deleteOrder(OrderRequest orderRequest);



}
