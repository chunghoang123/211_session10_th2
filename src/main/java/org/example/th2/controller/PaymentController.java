package org.example.th2.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.th2.dto.PaymentRequest;
import org.example.th2.service.PaymentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public String pay(
            @Valid
            @RequestBody PaymentRequest request
    ) {
        return paymentService.pay(request);
    }
}