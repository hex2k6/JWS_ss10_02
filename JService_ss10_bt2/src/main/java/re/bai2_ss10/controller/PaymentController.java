package re.bai2_ss10.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import re.bai2_ss10.dto.PaymentRequest;
import re.bai2_ss10.service.PaymentService;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public String pay(
            @Valid @RequestBody PaymentRequest request
    ) {

        return paymentService.pay(request);
    }
}
