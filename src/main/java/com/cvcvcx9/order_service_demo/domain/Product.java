package com.cvcvcx9.order_service_demo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;

@Entity
@Getter
public class Product {
    @Id @GeneratedValue
    private Long id;
    private String name;
    private int stock;

    public void decreaseStock(int quantity){
        if (stock < quantity){
            throw new IllegalArgumentException("재고 부족");
        }
        this.stock -= quantity;
    }
}
