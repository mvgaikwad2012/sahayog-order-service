package com.sahayog.microservices.sahayog_order_service.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderDetails {
    private int orderId;
    private List<OrderItem> itemList;
    private double totalBill;
}
