package org.example.th2.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.th2.dto.PaymentRequest;
import org.example.th2.entity.Order;
import org.example.th2.entity.UserAccount;
import org.example.th2.repository.OrderRepository;
import org.example.th2.repository.UserAccountRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Transactional
    public String pay(PaymentRequest request) {

        try {

            Order order = orderRepository.findById(
                    request.getOrderId()
            ).orElse(null);

            if (order == null) {
                log.warn(
                        "Không tìm thấy order {}",
                        request.getOrderId()
                );
                return "Order không tồn tại";
            }

            if (!order.getUser().getId()
                    .equals(request.getUserId())) {

                log.warn(
                        "User {} không sở hữu order {}",
                        request.getUserId(),
                        request.getOrderId()
                );

                return "Không có quyền thanh toán";
            }

            if ("PAID".equals(order.getStatus())) {

                log.warn(
                        "Order {} đã thanh toán",
                        order.getId()
                );

                return "Order đã PAID";
            }

            UserAccount account =
                    accountRepository
                            .findByUserId(
                                    request.getUserId()
                            )
                            .orElse(null);

            if (account == null) {

                log.warn(
                        "Không tìm thấy account user {}",
                        request.getUserId()
                );

                return "Không tìm thấy tài khoản";
            }

            if (account.getBalance()
                    < request.getAmount()) {

                log.warn(
                        "User {} không đủ tiền",
                        request.getUserId()
                );

                return "Không đủ số dư";
            }

            if (request.getAmount() == 9999) {
                throw new RuntimeException(
                        "Đứt kết nối DB"
                );
            }

            account.setBalance(
                    account.getBalance()
                            - request.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);
            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công order {}",
                    order.getId()
            );

            return "Thanh toán thành công";

        } catch (Exception e) {

            log.error(
                    "Lỗi hệ thống khi thanh toán",
                    e
            );

            throw e;
        }
    }
}