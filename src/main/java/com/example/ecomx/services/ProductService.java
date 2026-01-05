package com.example.ecomx.services;

import com.example.ecomx.dto.ProductCreateRequest;
import com.example.ecomx.dto.ProductUpdateRequest;
import com.example.ecomx.dto.ProductResponse;
import com.example.ecomx.entity.Category;
import com.example.ecomx.entity.Product;
import com.example.ecomx.entity.Role;
import com.example.ecomx.entity.User;
import com.example.ecomx.exception.UnauthorizedException;
import com.example.ecomx.repository.CategoryRepository;
import com.example.ecomx.repository.ProductRepository;
import com.example.ecomx.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UserRepository userRepository;

    public ProductResponse createProduct(Long userId, ProductCreateRequest request) {

        // Check user permissions
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (user.getRole() != Role.SELLER) {
            throw new UnauthorizedException("Only SELLER can create products");
        }

        Set<Category> categories = categoryRepository
                .findAllById(request.getCategoryIds())
                .stream()
                .collect(Collectors.toSet());

//        Set<Category> st = new HashSet<>();

        Product product = Product.Builder.product()
                .withName(request.getName())
                .withDescription(request.getDescription())
                .withPrice(request.getPrice())
                .withStock(request.getStock())
                .withStatus(request.getStatus())
                .withCategories(categories)
                .build();

        Product savedProduct = productRepository.save(product);
        return mapToResponse(savedProduct);
    }


    // Get product by ID
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findByIdWithCategories(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return mapToResponse(product);
    }

    // Update product
    public ProductResponse updateProduct(Long userId, Long id, ProductUpdateRequest request) {

        // Check user permissions
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (user.getRole() != Role.SELLER) {
            throw new UnauthorizedException("Only SELLER can update products");
        }

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (request.getName() != null)
            product.setName(request.getName());
        if (request.getDescription() != null)
            product.setDescription(request.getDescription());
        if (request.getPrice() != null)
            product.setPrice(request.getPrice());
        if (request.getCategoryIds() != null) {
            product.setCategories(
                    categoryRepository.findAllById(request.getCategoryIds())
                            .stream()
                            .collect(Collectors.toSet())
            );
        }

        Product updatedProduct = productRepository.save(product);
        return mapToResponse(updatedProduct);
    }

    // Delete product
    public void deleteProduct(Long userId, Long id) {
        // Check user permissions
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (user.getRole() != Role.SELLER) {
            throw new UnauthorizedException("Only SELLER can delete products");
        }
        
        productRepository.deleteById(id);
    }

    // Mapper
    private ProductResponse mapToResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setUuid(product.getUuid());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setCategories(
                product.getCategories()
                        .stream()
                        .map(Category::getName)
                        .collect(Collectors.toSet())
        );
        return response;
    }
}
