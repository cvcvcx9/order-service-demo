package com.cvcvcx9.order_service_demo.controller;

import com.cvcvcx9.order_service_demo.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public void order(@RequestParam Long productId, @RequestParam int qty){
        orderService.order(productId,qty);
    }
}
