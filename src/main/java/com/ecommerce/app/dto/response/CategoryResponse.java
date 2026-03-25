package com.ecommerce.app.dto.response;

public class CategoryResponse {
    private Long id;
    private String name;
    private String description;
    private String imageUrl;

    public CategoryResponse() {}

    public static CategoryResponseBuilder builder() { return new CategoryResponseBuilder(); }

    public static class CategoryResponseBuilder {
        private Long id; private String name; private String description; private String imageUrl;
        public CategoryResponseBuilder id(Long v) { this.id = v; return this; }
        public CategoryResponseBuilder name(String v) { this.name = v; return this; }
        public CategoryResponseBuilder description(String v) { this.description = v; return this; }
        public CategoryResponseBuilder imageUrl(String v) { this.imageUrl = v; return this; }
        public CategoryResponse build() {
            CategoryResponse r = new CategoryResponse();
            r.id = id; r.name = name; r.description = description; r.imageUrl = imageUrl;
            return r;
        }
    }

    public Long getId() { return id; } public void setId(Long v) { this.id = v; }
    public String getName() { return name; } public void setName(String v) { this.name = v; }
    public String getDescription() { return description; } public void setDescription(String v) { this.description = v; }
    public String getImageUrl() { return imageUrl; } public void setImageUrl(String v) { this.imageUrl = v; }
}
