package com.ecommerce.app.dto.response;

public class ProductImageResponse {
    private Long id;
    private String imageUrl;
    private String altText;
    private Integer sortOrder;

    public ProductImageResponse() {}

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String imageUrl; private String altText; private Integer sortOrder;
        public Builder id(Long v) { this.id = v; return this; }
        public Builder imageUrl(String v) { this.imageUrl = v; return this; }
        public Builder altText(String v) { this.altText = v; return this; }
        public Builder sortOrder(Integer v) { this.sortOrder = v; return this; }
        public ProductImageResponse build() {
            ProductImageResponse r = new ProductImageResponse();
            r.id = id; r.imageUrl = imageUrl; r.altText = altText; r.sortOrder = sortOrder; return r;
        }
    }

    public Long getId() { return id; } public void setId(Long v) { this.id = v; }
    public String getImageUrl() { return imageUrl; } public void setImageUrl(String v) { this.imageUrl = v; }
    public String getAltText() { return altText; } public void setAltText(String v) { this.altText = v; }
    public Integer getSortOrder() { return sortOrder; } public void setSortOrder(Integer v) { this.sortOrder = v; }
}
