package rs.ac.singidunum.restaurant_api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.ac.singidunum.restaurant_api.entities.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {
}