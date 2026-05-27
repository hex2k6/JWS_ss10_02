package re.bai2_ss10.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import re.bai2_ss10.entity.UserAccount;

import java.util.Optional;

public interface UserAccountRepository
        extends JpaRepository<UserAccount, Long> {

    Optional<UserAccount> findByUserId(Long userId);
}