package com.ecommerce.app.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private BigDecimal salePrice;
    private Integer stock;
    private String imageUrl;
    private String sku;
    private boolean active;
    private CategoryResponse category;
    private Double averageRating;
    private Integer reviewCount;
    private List<ProductImageResponse> images;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ProductResponse() {}

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String name; private String description;
        private BigDecimal price; private BigDecimal salePrice; private Integer stock;
        private String imageUrl; private String sku; private boolean active;
        private CategoryResponse category; private Double averageRating; private Integer reviewCount;
        private List<ProductImageResponse> images; private LocalDateTime createdAt; private LocalDateTime updatedAt;

        public Builder id(Long v) { this.id = v; return this; }
        public Builder name(String v) { this.name = v; return this; }
        public Builder description(String v) { this.description = v; return this; }
        public Builder price(BigDecimal v) { this.price = v; return this; }
        public Builder salePrice(BigDecimal v) { this.salePrice = v; return this; }
        public Builder stock(Integer v) { this.stock = v; return this; }
        public Builder imageUrl(String v) { this.imageUrl = v; return this; }
        public Builder sku(String v) { this.sku = v; return this; }
        public Builder active(boolean v) { this.active = v; return this; }
        public Builder category(CategoryResponse v) { this.category = v; return this; }
        public Builder averageRating(Double v) { this.averageRating = v; return this; }
        public Builder reviewCount(Integer v) { this.reviewCount = v; return this; }
        public Builder images(List<ProductImageResponse> v) { this.images = v; return this; }
        public Builder createdAt(LocalDateTime v) { this.createdAt = v; return this; }
        public Builder updatedAt(LocalDateTime v) { this.updatedAt = v; return this; }
        public ProductResponse build() {
            ProductResponse r = new ProductResponse();
            r.id = id; r.name = name; r.description = description; r.price = price;
            r.salePrice = salePrice; r.stock = stock; r.imageUrl = imageUrl; r.sku = sku;
            r.active = active; r.category = category; r.averageRating = averageRating;
            r.reviewCount = reviewCount; r.images = images; r.createdAt = createdAt; r.updatedAt = updatedAt;
            return r;
        }
    }

    public Long getId() { return id; } public void setId(Long v) { this.id = v; }
    public String getName() { return name; } public void setName(String v) { this.name = v; }
    public String getDescription() { return description; } public void setDescription(String v) { this.description = v; }
    public BigDecimal getPrice() { return price; } public void setPrice(BigDecimal v) { this.price = v; }
    public BigDecimal getSalePrice() { return salePrice; } public void setSalePrice(BigDecimal v) { this.salePrice = v; }
    public Integer getStock() { return stock; } public void setStock(Integer v) { this.stock = v; }
    public String getImageUrl() { return imageUrl; } public void setImageUrl(String v) { this.imageUrl = v; }
    public String getSku() { return sku; } public void setSku(String v) { this.sku = v; }
    public boolean isActive() { return active; } public void setActive(boolean v) { this.active = v; }
    public CategoryResponse getCategory() { return category; } public void setCategory(CategoryResponse v) { this.category = v; }
    public Double getAverageRating() { return averageRating; } public void setAverageRating(Double v) { this.averageRating = v; }
    public Integer getReviewCount() { return reviewCount; } public void setReviewCount(Integer v) { this.reviewCount = v; }
    public List<ProductImageResponse> getImages() { return images; } public void setImages(List<ProductImageResponse> v) { this.images = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime v) { this.updatedAt = v; }
}
