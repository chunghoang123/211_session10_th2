package org.example.th2.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.th2.dto.CreateOrderRequest;
import org.example.th2.entity.Order;
import org.example.th2.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order create(
            @Valid
            @RequestBody CreateOrderRequest request
    ) {
        return orderService.createOrder(request);
    }
}