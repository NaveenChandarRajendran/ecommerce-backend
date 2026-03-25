package com.ecommerce.app.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
public class Product extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "sale_price", precision = 10, scale = 2)
    private BigDecimal salePrice;

    @Column(nullable = false)
    private Integer stock = 0;

    @Column(length = 500)
    private String imageUrl;

    @Column(length = 100)
    private String sku;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Review> reviews = new ArrayList<>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductImage> images = new ArrayList<>();

    public Product() {}

    public static ProductBuilder builder() { return new ProductBuilder(); }

    public static class ProductBuilder {
        private String name, description, imageUrl, sku;
        private BigDecimal price, salePrice;
        private Integer stock = 0;
        private boolean active = true;
        private Category category;

        public ProductBuilder name(String v) { this.name = v; return this; }
        public ProductBuilder description(String v) { this.description = v; return this; }
        public ProductBuilder price(BigDecimal v) { this.price = v; return this; }
        public ProductBuilder salePrice(BigDecimal v) { this.salePrice = v; return this; }
        public ProductBuilder stock(Integer v) { this.stock = v; return this; }
        public ProductBuilder imageUrl(String v) { this.imageUrl = v; return this; }
        public ProductBuilder sku(String v) { this.sku = v; return this; }
        public ProductBuilder active(boolean v) { this.active = v; return this; }
        public ProductBuilder category(Category v) { this.category = v; return this; }

        public Product build() {
            Product p = new Product();
            p.name = name; p.description = description; p.price = price;
            p.salePrice = salePrice; p.stock = stock; p.imageUrl = imageUrl;
            p.sku = sku; p.active = active; p.category = category;
            return p;
        }
    }

    public String getName() { return name; }
    public void setName(String v) { this.name = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { this.description = v; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal v) { this.price = v; }
    public BigDecimal getSalePrice() { return salePrice; }
    public void setSalePrice(BigDecimal v) { this.salePrice = v; }
    public Integer getStock() { return stock; }
    public void setStock(Integer v) { this.stock = v; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String v) { this.imageUrl = v; }
    public String getSku() { return sku; }
    public void setSku(String v) { this.sku = v; }
    public boolean isActive() { return active; }
    public void setActive(boolean v) { this.active = v; }
    public Category getCategory() { return category; }
    public void setCategory(Category v) { this.category = v; }
    public List<Review> getReviews() { return reviews; }
    public void setReviews(List<Review> v) { this.reviews = v; }
    public List<ProductImage> getImages() { return images; }
    public void setImages(List<ProductImage> v) { this.images = v; }
}
