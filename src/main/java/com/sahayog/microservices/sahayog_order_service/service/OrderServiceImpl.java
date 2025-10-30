package com.sahayog.microservices.sahayog_order_service.service;

import com.sahayog.microservices.sahayog_order_service.repository.OrderRepo;
import com.sahayog.microservices.sahayog_order_service.repository.entity.OrderEntity;
import com.sahayog.microservices.sahayog_order_service.vo.OrderDetails;
import com.sahayog.microservices.sahayog_order_service.vo.OrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    OrderRepo orderRepo;

    static double totalPrice = 0;
    @Override
    public OrderDetails createOrder(int cartId, List<OrderItem> itemList) {

        itemList.stream().forEach(x->{
            totalPrice = totalPrice + x.getProduct() .getPrice() * x.getCount();
        });
        OrderDetails orderDetails = new OrderDetails();
        orderDetails.setTotalBill(totalPrice);
        orderDetails.setItemList(itemList);

        OrderEntity order = new OrderEntity();
        order.setTotalBill(totalPrice);
        order.setCartId(cartId);
        // commit all the changes
//        orderRepo.save(order);
        return orderDetails;
    }
}
