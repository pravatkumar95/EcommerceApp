package com.pks.entity;
import com.pks.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
@Data
@Entity
@Table(name="order")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long orderId;
    private Long productId;
    private Integer quantity;
    private OrderStatus status;
    private Long userID;
    private String message;
    private LocalDateTime createdOn;
    private LocalDateTime modifiedOn;


}
