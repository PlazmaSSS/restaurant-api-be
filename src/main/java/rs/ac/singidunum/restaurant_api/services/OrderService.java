package rs.ac.singidunum.restaurant_api.services;

import org.springframework.stereotype.Service;
import rs.ac.singidunum.restaurant_api.dto.OrderDTO;
import rs.ac.singidunum.restaurant_api.entities.Order;
import rs.ac.singidunum.restaurant_api.entities.User;
import rs.ac.singidunum.restaurant_api.repositories.OrderRepository;
import rs.ac.singidunum.restaurant_api.repositories.UserRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll().stream().map(order -> {
            OrderDTO dto = new OrderDTO();
            dto.setId(order.getId());
            dto.setTotalAmount(order.getTotalAmount());
            dto.setDate(order.getDate());
            dto.setStatus(order.getStatus());
            dto.setUserId(order.getUser().getId());
            return dto;
        }).collect(Collectors.toList());
    }

    public OrderDTO createOrder(OrderDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        Order order = new Order();
        order.setTotalAmount(dto.getTotalAmount() != null ? dto.getTotalAmount() : 0.0);
        order.setDate(dto.getDate() != null ? dto.getDate() : LocalDate.now());
        order.setStatus(dto.getStatus() != null ? dto.getStatus() : "U toku");
        order.setUser(user);

        Order savedOrder = orderRepository.save(order);
        dto.setId(savedOrder.getId());
        dto.setDate(savedOrder.getDate());
        dto.setStatus(savedOrder.getStatus());
        return dto;
    }

    public void deleteOrder(Integer id) {
        orderRepository.deleteById(id);
    }
}