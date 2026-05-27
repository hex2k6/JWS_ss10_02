package re.bai2_ss10.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import re.bai2_ss10.dto.AccountRequest;
import re.bai2_ss10.entity.User;
import re.bai2_ss10.entity.UserAccount;
import re.bai2_ss10.repository.UserAccountRepository;
import re.bai2_ss10.repository.UserRepository;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final UserRepository userRepository;

    private final UserAccountRepository accountRepository;

    @PostMapping
    public UserAccount create(
            @Valid @RequestBody AccountRequest request
    ) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow();

        UserAccount account =
                new UserAccount(
                        null,
                        user,
                        request.getBalance()
                );

        return accountRepository.save(account);
    }
}
