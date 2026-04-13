package re.ss07bt02.service;

import org.springframework.stereotype.Service;
import re.ss07bt02.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<String> getCategories() {
        return categoryRepository.findAllCategories();
    }
}
