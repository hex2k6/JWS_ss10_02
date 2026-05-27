package re.bai2_ss10.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import re.bai2_ss10.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}