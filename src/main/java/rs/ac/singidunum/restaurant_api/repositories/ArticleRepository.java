package rs.ac.singidunum.restaurant_api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.ac.singidunum.restaurant_api.entities.Article;

public interface ArticleRepository extends JpaRepository<Article, Integer> {
}