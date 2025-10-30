package com.sahayog.microservices.sahayog_order_service.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderItem {
    private Product product;
    private int count;
    private int userId;
}
