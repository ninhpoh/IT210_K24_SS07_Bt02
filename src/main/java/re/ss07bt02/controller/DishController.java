package re.ss07bt02.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import re.ss07bt02.model.Dish;
import re.ss07bt02.service.CategoryService;

import java.util.List;

@Controller
public class DishController {

    private final CategoryService categoryService;

    public DishController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @ModelAttribute("categories")
    public List<String> categories() {
        return categoryService.getCategories();
    }

    @GetMapping("/dish/add")
    public String addDish(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    @GetMapping("/dish/edit")
    public String editDish(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-edit";
    }

    @GetMapping("/dish/search")
    public String searchDish() {
        return "dish-search";
    }
}
