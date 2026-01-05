package com.example.ecomx.controller;

import com.example.ecomx.dto.ProductCreateRequest;
import com.example.ecomx.dto.ProductUpdateRequest;
import com.example.ecomx.dto.ProductResponse;
import com.example.ecomx.services.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(
            @RequestHeader("X-User-Id") Long userId,
            @Valid @RequestBody ProductCreateRequest request) {
        return productService.createProduct(userId, request);
    }

    @GetMapping("/get/{id}")
    public ProductResponse getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PutMapping("/update/{id}")
    public ProductResponse updateProduct(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long id,
            @RequestBody ProductUpdateRequest request) {
        return productService.updateProduct(userId, id, request);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long id) {
        productService.deleteProduct(userId, id);
    }
}
