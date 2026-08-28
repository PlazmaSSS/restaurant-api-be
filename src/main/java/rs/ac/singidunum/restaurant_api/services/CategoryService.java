package rs.ac.singidunum.restaurant_api.services;

import org.springframework.stereotype.Service;
import rs.ac.singidunum.restaurant_api.dto.CategoryDTO;
import rs.ac.singidunum.restaurant_api.entities.Category;
import rs.ac.singidunum.restaurant_api.repositories.CategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryDTO> getAllCategories() {
        return categoryRepository.findAll().stream().map(category -> {
            CategoryDTO dto = new CategoryDTO();
            dto.setId(category.getId());
            dto.setName(category.getName());
            return dto;
        }).collect(Collectors.toList());
    }

    public CategoryDTO createCategory(CategoryDTO dto) {
        Category category = new Category();
        category.setName(dto.getName());
        Category savedCategory = categoryRepository.save(category);
        dto.setId(savedCategory.getId());
        return dto;
    }

    public void deleteCategory(Integer id) {
        categoryRepository.deleteById(id);
    }
}