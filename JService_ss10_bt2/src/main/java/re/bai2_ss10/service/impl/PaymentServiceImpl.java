package re.bai2_ss10.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.bai2_ss10.dto.PaymentRequest;
import re.bai2_ss10.entity.Order;
import re.bai2_ss10.entity.UserAccount;
import re.bai2_ss10.repository.OrderRepository;
import re.bai2_ss10.repository.UserAccountRepository;
import re.bai2_ss10.service.PaymentService;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final OrderRepository orderRepository;

    private final UserAccountRepository accountRepository;

    @Override
    @Transactional
    public String pay(PaymentRequest request) {

        try {

            log.info(
                    "Bắt đầu thanh toán: orderId={}, userId={}, amount={}",
                    request.getOrderId(),
                    request.getUserId(),
                    request.getAmount()
            );

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy orderId={}", request.getOrderId());
                        return new RuntimeException("Order không tồn tại");
                    });

            if (!order.getUser().getId().equals(request.getUserId())) {

                log.warn(
                        "User={} cố thanh toán order không thuộc sở hữu",
                        request.getUserId()
                );

                return "Order không thuộc user";
            }

            if ("PAID".equals(order.getStatus())) {

                log.warn(
                        "Order={} đã được thanh toán trước đó",
                        order.getId()
                );

                return "Order đã thanh toán";
            }

            UserAccount account = accountRepository
                    .findByUserId(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn(
                                "Không tìm thấy account của user={}",
                                request.getUserId()
                        );

                        return new RuntimeException("Account không tồn tại");
                    });

            if (account.getBalance() < request.getAmount()) {

                log.warn(
                        "Tài khoản không đủ tiền: userId={}, balance={}",
                        request.getUserId(),
                        account.getBalance()
                );

                return "Không đủ tiền";
            }

            // Giả lập lỗi DB
            if (request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            account.setBalance(
                    account.getBalance() - request.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);

            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công: orderId={}, userId={}, số dư còn lại={}",
                    order.getId(),
                    request.getUserId(),
                    account.getBalance()
            );

            return "Thanh toán thành công";

        } catch (Exception e) {

            log.error(
                    "Lỗi hệ thống khi thanh toán orderId={}",
                    request.getOrderId(),
                    e
            );

            throw e;
        }
    }
}