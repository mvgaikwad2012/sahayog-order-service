package com.sahayog.microservices.sahayog_order_service.vo;

import lombok.Data;

@Data
public class Product {
    int id;
    String p_name;
    double price;

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", p_name='" + p_name + '\'' +
                ", price=" + price +
                '}';
    }
}
