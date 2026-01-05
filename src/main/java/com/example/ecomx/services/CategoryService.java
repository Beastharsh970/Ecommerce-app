package com.example.ecomx.services;

import com.example.ecomx.dto.CategoryCreateRequest;
import com.example.ecomx.dto.CategoryUpdateRequest;
import com.example.ecomx.dto.CategoryResponse;
import com.example.ecomx.entity.Category;
import com.example.ecomx.entity.Role;
import com.example.ecomx.entity.User;
import com.example.ecomx.exception.UnauthorizedException;
import com.example.ecomx.repository.CategoryRepository;
import com.example.ecomx.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UserRepository userRepository;

    // Create category
    public CategoryResponse createCategory(Long userId, CategoryCreateRequest request) {

        // Check user permissions
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (user.getRole() != Role.SELLER) {
            throw new UnauthorizedException("Only SELLER can create categories");
        }

        Category category = Category.Builder.category()
                .withName(request.getName())
                .withDescription(request.getDescription())
                .build();

        Category savedCategory = categoryRepository.save(category);
        return mapToResponse(savedCategory);
    }

    // Get category by ID
    public CategoryResponse getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return mapToResponse(category);
    }

    // Update category
    public CategoryResponse updateCategory(Long userId, Long id, CategoryUpdateRequest request) {

        // Check user permissions
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (user.getRole() != Role.SELLER) {
            throw new UnauthorizedException("Only SELLER can update categories");
        }

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (request.getName() != null)
            category.setName(request.getName());
        if (request.getDescription() != null)
            category.setDescription(request.getDescription());

        Category updatedCategory = categoryRepository.save(category);
        return mapToResponse(updatedCategory);
    }

    // Delete category
    public void deleteCategory(Long userId, Long id) {
        // Check user permissions
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (user.getRole() != Role.SELLER) {
            throw new UnauthorizedException("Only SELLER can delete categories");
        }
        
        categoryRepository.deleteById(id);
    }

    // Mapper
    private CategoryResponse mapToResponse(Category category) {
        CategoryResponse response = new CategoryResponse();
        response.setId(category.getId());
        response.setUuid(category.getUuid());
        response.setName(category.getName());
        response.setDescription(category.getDescription());
        return response;
    }
}