package org.example.th2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.th2.dto.CreateOrderRequest;
import org.example.th2.entity.Order;
import org.example.th2.entity.User;
import org.example.th2.repository.OrderRepository;
import org.example.th2.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy user"));

        Order order = new Order();

        order.setUser(user);
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus("PENDING");

        log.info(
                "Tạo order mới cho user {}",
                user.getId()
        );

        return orderRepository.save(order);
    }
}