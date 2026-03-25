package com.ecommerce.app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
public class Review extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private Integer rating;

    @Column(length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String comment;

    public Review() {}

    public static ReviewBuilder builder() { return new ReviewBuilder(); }

    public static class ReviewBuilder {
        private Product product; private User user;
        private Integer rating; private String title; private String comment;

        public ReviewBuilder product(Product v) { this.product = v; return this; }
        public ReviewBuilder user(User v) { this.user = v; return this; }
        public ReviewBuilder rating(Integer v) { this.rating = v; return this; }
        public ReviewBuilder title(String v) { this.title = v; return this; }
        public ReviewBuilder comment(String v) { this.comment = v; return this; }

        public Review build() {
            Review r = new Review();
            r.product = product; r.user = user; r.rating = rating;
            r.title = title; r.comment = comment;
            return r;
        }
    }

    public Product getProduct() { return product; }
    public void setProduct(Product v) { this.product = v; }
    public User getUser() { return user; }
    public void setUser(User v) { this.user = v; }
    public Integer getRating() { return rating; }
    public void setRating(Integer v) { this.rating = v; }
    public String getTitle() { return title; }
    public void setTitle(String v) { this.title = v; }
    public String getComment() { return comment; }
    public void setComment(String v) { this.comment = v; }
}
