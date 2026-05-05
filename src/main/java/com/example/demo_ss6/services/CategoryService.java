package com.example.demo_ss6.services;

import com.example.demo_ss6.models.Category;
import com.example.demo_ss6.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getCategoryList() {
        return categoryRepository.findAll();
    }

    public boolean createCategory(Category newCategory) {
        categoryRepository.save(newCategory);
        return true;
    }

    public boolean deleteCategory(Long id) {
        categoryRepository.deleteById(id);
        return true;
    }

    public boolean updateCategory(Long id) {
        //Tìm category muốn update
        Category updateCategory = categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy mục cần tìm"));

        //Cập nhật
        updateCategory.setTitle("Bánh kẹo");

        return true;

    }
}
