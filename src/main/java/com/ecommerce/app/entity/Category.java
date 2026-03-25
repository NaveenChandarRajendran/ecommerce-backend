package com.ecommerce.app.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
public class Category extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(length = 500)
    private String imageUrl;

    @OneToMany(mappedBy = "category")
    private List<Product> products = new ArrayList<>();

    public Category() {}

    public static CategoryBuilder builder() { return new CategoryBuilder(); }

    public static class CategoryBuilder {
        private String name, description, imageUrl;

        public CategoryBuilder name(String v) { this.name = v; return this; }
        public CategoryBuilder description(String v) { this.description = v; return this; }
        public CategoryBuilder imageUrl(String v) { this.imageUrl = v; return this; }

        public Category build() {
            Category c = new Category();
            c.name = name; c.description = description; c.imageUrl = imageUrl;
            return c;
        }
    }

    public String getName() { return name; }
    public void setName(String v) { this.name = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { this.description = v; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String v) { this.imageUrl = v; }
    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> v) { this.products = v; }
}
