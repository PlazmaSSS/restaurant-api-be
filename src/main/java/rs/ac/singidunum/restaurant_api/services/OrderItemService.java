package rs.ac.singidunum.restaurant_api.services;

import org.springframework.stereotype.Service;
import rs.ac.singidunum.restaurant_api.dto.OrderItemDTO;
import rs.ac.singidunum.restaurant_api.entities.Article;
import rs.ac.singidunum.restaurant_api.entities.Order;
import rs.ac.singidunum.restaurant_api.entities.OrderItem;
import rs.ac.singidunum.restaurant_api.repositories.ArticleRepository;
import rs.ac.singidunum.restaurant_api.repositories.OrderItemRepository;
import rs.ac.singidunum.restaurant_api.repositories.OrderRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final OrderRepository orderRepository;
    private final ArticleRepository articleRepository;

    public OrderItemService(OrderItemRepository orderItemRepository,
                            OrderRepository orderRepository,
                            ArticleRepository articleRepository) {
        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
        this.articleRepository = articleRepository;
    }

    public List<OrderItemDTO> getAllOrderItems() {
        return orderItemRepository.findAll().stream().map(item -> {
            OrderItemDTO dto = new OrderItemDTO();
            dto.setId(item.getId());
            dto.setOrderId(item.getOrder().getId());
            dto.setArticleId(item.getArticle().getId());
            dto.setArticleName(item.getArticle().getName());
            dto.setQuantity(item.getQuantity());
            return dto;
        }).collect(Collectors.toList());
    }

    public OrderItemDTO createOrderItem(OrderItemDTO dto) {
        Order order = orderRepository.findById(dto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        Article article = articleRepository.findById(dto.getArticleId())
                .orElseThrow(() -> new RuntimeException("Блюдо не найдено"));

        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setArticle(article);
        item.setQuantity(dto.getQuantity());

        OrderItem savedItem = orderItemRepository.save(item);

        dto.setId(savedItem.getId());
        dto.setArticleName(article.getName());
        return dto;
    }

    public void deleteOrderItem(Integer id) {
        orderItemRepository.deleteById(id);
    }
}