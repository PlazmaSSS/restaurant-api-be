package rs.ac.singidunum.restaurant_api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.ac.singidunum.restaurant_api.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}