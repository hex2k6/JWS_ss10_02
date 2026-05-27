package re.bai2_ss10.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import re.bai2_ss10.dto.OrderRequest;
import re.bai2_ss10.entity.Order;
import re.bai2_ss10.entity.User;
import re.bai2_ss10.repository.OrderRepository;
import re.bai2_ss10.repository.UserRepository;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final UserRepository userRepository;

    private final OrderRepository orderRepository;

    @PostMapping
    public Order create(
            @Valid @RequestBody OrderRequest request
    ) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow();

        Order order = new Order(
                null,
                user,
                request.getTotalAmount(),
                "PENDING"
        );

        return orderRepository.save(order);
    }
}
