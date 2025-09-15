package com.cvcvcx9.order_service_demo.repository;

import com.cvcvcx9.order_service_demo.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}