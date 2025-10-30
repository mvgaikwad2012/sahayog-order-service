package com.sahayog.microservices.sahayog_order_service.repository;

import com.sahayog.microservices.sahayog_order_service.repository.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<OrderEntity,Integer> {
}
