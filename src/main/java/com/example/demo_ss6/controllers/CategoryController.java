package com.example.demo_ss6.controllers;

import com.example.demo_ss6.models.Category;
import com.example.demo_ss6.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("categories")
public class CategoryController {
    @Autowired
    CategoryService categoryService;

    @GetMapping()
    @ResponseBody
    public List<Category> getCategories() {
        return categoryService.getCategoryList();
    }

    @PostMapping
    @ResponseBody
    public String addCategory() {
        Category newCategory = new Category();
        newCategory.setTitle("Máy móc");
        newCategory.setTitle("Quần áo");
        categoryService.createCategory(newCategory);
        return "Ok";
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return "Ok";
    }

    @PatchMapping("/{id}")
    @ResponseBody
    public String updateCategory(@PathVariable Long id) {
        categoryService.updateCategory(id);
        return "Ok";
    }
}
