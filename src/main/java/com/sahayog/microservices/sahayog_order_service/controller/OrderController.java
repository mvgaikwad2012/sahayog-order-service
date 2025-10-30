package com.sahayog.microservices.sahayog_order_service.controller;

import com.sahayog.microservices.sahayog_order_service.service.OrderService;
import com.sahayog.microservices.sahayog_order_service.vo.OrderDetails;
import com.sahayog.microservices.sahayog_order_service.vo.OrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;
    public OrderDetails createOrder(@RequestParam int cartId, @RequestBody List<OrderItem> itemList){
        return orderService.createOrder(cartId, itemList);
    }

}
