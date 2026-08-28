package rs.ac.singidunum.restaurant_api.services;

import org.springframework.stereotype.Service;
import rs.ac.singidunum.restaurant_api.dto.ArticleDTO;
import rs.ac.singidunum.restaurant_api.entities.Article;
import rs.ac.singidunum.restaurant_api.entities.Category;
import rs.ac.singidunum.restaurant_api.repositories.ArticleRepository;
import rs.ac.singidunum.restaurant_api.repositories.CategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public ArticleService(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    // 1. Чтение (READ)
    public List<ArticleDTO> getAllArticles() {
        return articleRepository.findAll().stream().map(article -> {
            ArticleDTO dto = new ArticleDTO();
            dto.setId(article.getId());
            dto.setName(article.getName());
            dto.setPrice(article.getPrice());
            dto.setCategoryName(article.getCategory().getName());
            dto.setCategoryId(article.getCategory().getId());
            return dto;
        }).collect(Collectors.toList());
    }

    // 2. Создание (CREATE)
    public ArticleDTO createArticle(ArticleDTO dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Категория не найдена"));

        Article article = new Article();
        article.setName(dto.getName());
        article.setPrice(dto.getPrice());
        article.setCategory(category);

        Article savedArticle = articleRepository.save(article);
        dto.setId(savedArticle.getId());
        dto.setCategoryName(category.getName());
        return dto;
    }

    // 3. Удаление (DELETE)
    public void deleteArticle(Integer id) {
        articleRepository.deleteById(id);
    }
}