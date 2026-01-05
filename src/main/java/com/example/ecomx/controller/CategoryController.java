package com.example.ecomx.controller;

import com.example.ecomx.dto.CategoryCreateRequest;
import com.example.ecomx.dto.CategoryUpdateRequest;
import com.example.ecomx.dto.CategoryResponse;
import com.example.ecomx.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(
            @RequestHeader("X-User-Id") Long userId,
            @Valid @RequestBody CategoryCreateRequest request) {
        return categoryService.createCategory(userId, request);
    }

    @GetMapping("/get/{id}")
    public CategoryResponse getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }

    @PutMapping("/update/{id}")
    public CategoryResponse updateCategory(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long id,
            @RequestBody CategoryUpdateRequest request) {
        return categoryService.updateCategory(userId, id, request);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long id) {
        categoryService.deleteCategory(userId, id);
    }
}
