package org.example.th2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.th2.dto.CreateAccountRequest;
import org.example.th2.entity.User;
import org.example.th2.entity.UserAccount;
import org.example.th2.repository.UserAccountRepository;
import org.example.th2.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public UserAccount createAccount(CreateAccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy user"));

        UserAccount account = new UserAccount();

        account.setUser(user);
        account.setBalance(request.getBalance());

        log.info(
                "Khởi tạo tài khoản cho user {}",
                user.getId()
        );

        return accountRepository.save(account);
    }
}