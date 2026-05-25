package org.example.th2.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.th2.dto.CreateAccountRequest;
import org.example.th2.entity.UserAccount;
import org.example.th2.service.AccountService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public UserAccount create(
            @Valid
            @RequestBody CreateAccountRequest request
    ) {
        return accountService.createAccount(request);
    }
}