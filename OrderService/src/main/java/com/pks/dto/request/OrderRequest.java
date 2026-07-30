package com.pks.dto.request;

import com.pks.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {
    private Long productId;
    private Integer quantity;
    private OrderStatus status;
    private Long userID;
    private String message;
}
