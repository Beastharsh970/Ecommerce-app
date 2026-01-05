package com.example.ecomx.repository;

import com.example.ecomx.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("""
        SELECT p FROM Product p
        LEFT JOIN FETCH p.categories
        WHERE p.id = :id
    """)
    Optional<Product> findByIdWithCategories(Long id);
}

