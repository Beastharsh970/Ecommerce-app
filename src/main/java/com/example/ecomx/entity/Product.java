package com.example.ecomx.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "categories")
public class Product extends AbstractAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, unique = true)
    private String uuid;

    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stock;

    @Column(nullable = false)
    private String status;

    @ManyToMany
    @JoinTable(
            name = "product_category",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories = new HashSet<>();

    @PrePersist
    protected void onCreate() {
        if (this.uuid == null) {
            this.uuid = UUID.randomUUID().toString();
        }
    }

    /* ---------- STEP BUILDER PATTERN ---------- */

    public interface NameStep {
        DescriptionStep withName(String name);
    }

    public interface DescriptionStep {
        PriceStep withDescription(String description);
    }

    public interface PriceStep {
        StockStep withPrice(BigDecimal price);
    }

    public interface StockStep {
        StatusStep withStock(Integer stock);
    }

    public interface StatusStep {
        CategoryStep withStatus(String status);
    }

    public interface CategoryStep {
        BuildStep withCategories(Set<Category> categories);
    }

    public interface BuildStep {
        Product build();
    }

    public static class Builder implements
            NameStep,
            DescriptionStep,
            PriceStep,
            StockStep,
            StatusStep,
            CategoryStep,
            BuildStep {

        private String name;
        private String description;
        private BigDecimal price;
        private Integer stock;
        private String status;
        private Set<Category> categories = new HashSet<>();

        private Builder() {}

        public static NameStep product() {
            return new Builder();
        }

        @Override
        public DescriptionStep withName(String name) {
            this.name = name;
            return this;
        }

        @Override
        public PriceStep withDescription(String description) {
            this.description = description;
            return this;
        }

        @Override
        public StockStep withPrice(BigDecimal price) {
            this.price = price;
            return this;
        }

        @Override
        public StatusStep withStock(Integer stock) {
            this.stock = stock;
            return this;
        }

        @Override
        public CategoryStep withStatus(String status) {
            this.status = status;
            return this;
        }

        @Override
        public BuildStep withCategories(Set<Category> categories) {
            this.categories = categories;
            return this;
        }

        @Override
        public Product build() {
            Product product = new Product();
            product.setName(this.name);
            product.setDescription(this.description);
            product.setPrice(this.price);
            product.setStock(this.stock);
            product.setStatus(this.status);
            product.setCategories(this.categories);
            return product;
        }
    }
}
