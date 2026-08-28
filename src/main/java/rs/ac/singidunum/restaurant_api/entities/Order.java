package rs.ac.singidunum.restaurant_api.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "orders") // Имя таблицы orders, т.к. order - зарезервированное слово в SQL
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Double totalAmount = 0.0;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private String status; // "U toku" или "Zavrseno"

    // Связь: Много заказов могут быть созданы одним пользователем (официантом)
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Order() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}