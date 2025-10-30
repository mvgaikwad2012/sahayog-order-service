package com.sahayog.microservices.sahayog_order_service.service;

import com.sahayog.microservices.sahayog_order_service.vo.OrderDetails;
import com.sahayog.microservices.sahayog_order_service.vo.OrderItem;

import java.util.List;

public interface OrderService {
    OrderDetails createOrder(int cartId, List<OrderItem> itemList);
}
