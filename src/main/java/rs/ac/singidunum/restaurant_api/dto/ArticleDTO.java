package rs.ac.singidunum.restaurant_api.dto;

public class ArticleDTO {
    private Integer id;
    private String name;
    private Double price;
    private String categoryName;
    private Integer categoryId; // Добавили ID категории для создания

    public ArticleDTO() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
}