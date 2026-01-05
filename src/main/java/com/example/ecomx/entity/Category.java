package com.example.ecomx.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "products")
public class Category extends AbstractAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, unique = true)
    private String uuid;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @ManyToMany(mappedBy = "categories")
    private Set<Product> products = new HashSet<>();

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
        BuildStep withDescription(String description);
    }

    public interface BuildStep {
        Category build();
    }

    public static class Builder implements NameStep, DescriptionStep, BuildStep {

        private String name;
        private String description;

        private Builder() {}

        public static NameStep category() {
            return new Builder();
        }

        @Override
        public DescriptionStep withName(String name) {
            this.name = name;
            return this;
        }

        @Override
        public BuildStep withDescription(String description) {
            this.description = description;
            return this;
        }

        @Override
        public Category build() {
            Category category = new Category();
            category.setName(this.name);
            category.setDescription(this.description);
            return category;
        }
    }
}
