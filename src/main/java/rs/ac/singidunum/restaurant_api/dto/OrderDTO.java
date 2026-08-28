package rs.ac.singidunum.restaurant_api.dto;

import java.time.LocalDate;

public class OrderDTO {
    private Integer id;
    private Double totalAmount;
    private LocalDate date;
    private String status;
    private Integer userId;

    public OrderDTO() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
}