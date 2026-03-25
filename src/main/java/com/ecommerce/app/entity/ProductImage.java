package com.ecommerce.app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product_images")
public class ProductImage extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "image_url", nullable = false, length = 500)
    private String imageUrl;

    @Column(name = "alt_text", length = 200)
    private String altText;

    @Column(name = "sort_order")
    private Integer sortOrder = 0;

    public ProductImage() {}

    public static ProductImageBuilder builder() { return new ProductImageBuilder(); }

    public static class ProductImageBuilder {
        private Product product; private String imageUrl; private String altText; private Integer sortOrder = 0;

        public ProductImageBuilder product(Product v) { this.product = v; return this; }
        public ProductImageBuilder imageUrl(String v) { this.imageUrl = v; return this; }
        public ProductImageBuilder altText(String v) { this.altText = v; return this; }
        public ProductImageBuilder sortOrder(Integer v) { this.sortOrder = v; return this; }

        public ProductImage build() {
            ProductImage pi = new ProductImage();
            pi.product = product; pi.imageUrl = imageUrl;
            pi.altText = altText; pi.sortOrder = sortOrder;
            return pi;
        }
    }

    public Product getProduct() { return product; }
    public void setProduct(Product v) { this.product = v; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String v) { this.imageUrl = v; }
    public String getAltText() { return altText; }
    public void setAltText(String v) { this.altText = v; }
    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer v) { this.sortOrder = v; }
}
