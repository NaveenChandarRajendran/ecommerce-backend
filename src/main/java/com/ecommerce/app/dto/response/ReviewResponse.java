package com.ecommerce.app.dto.response;

import java.time.LocalDateTime;

public class ReviewResponse {
    private Long id; private Long productId; private Long userId;
    private String userFirstName; private String userLastName;
    private Integer rating; private String title; private String comment;
    private LocalDateTime createdAt;

    public ReviewResponse() {}

    public Long getId() { return id; } public void setId(Long v) { this.id = v; }
    public Long getProductId() { return productId; } public void setProductId(Long v) { this.productId = v; }
    public Long getUserId() { return userId; } public void setUserId(Long v) { this.userId = v; }
    public String getUserFirstName() { return userFirstName; } public void setUserFirstName(String v) { this.userFirstName = v; }
    public String getUserLastName() { return userLastName; } public void setUserLastName(String v) { this.userLastName = v; }
    public Integer getRating() { return rating; } public void setRating(Integer v) { this.rating = v; }
    public String getTitle() { return title; } public void setTitle(String v) { this.title = v; }
    public String getComment() { return comment; } public void setComment(String v) { this.comment = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }
}
