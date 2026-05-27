package re.bai2_ss10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.bai2_ss10.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}