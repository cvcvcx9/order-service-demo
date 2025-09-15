package com.cvcvcx9.order_service_demo.service;

import com.cvcvcx9.order_service_demo.domain.Product;
import com.cvcvcx9.order_service_demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    private final ProductRepository productRepository;

    @Transactional(readOnly = false)
    public void order(Long productId, int qty){
        Product p = productRepository.findById(productId).orElseThrow(() -> new IllegalArgumentException("상품 없음"));

        log.info("before: id={}, name={}, stock={}", p.getId(), p.getName(), p.getStock());
        p.decreaseStock(qty);
        log.info("after : id={}, stock={}", p.getId(), p.getStock());

        if (qty > 5) throw new RuntimeException("테스트용 예외로 롤백");

    }
}
