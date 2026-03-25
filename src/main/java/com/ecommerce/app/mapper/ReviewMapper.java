package com.ecommerce.app.mapper;

import com.ecommerce.app.dto.response.ReviewResponse;
import com.ecommerce.app.entity.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    public ReviewResponse toResponse(Review review) {
        if (review == null) return null;
        ReviewResponse r = new ReviewResponse();
        r.setId(review.getId());
        r.setProductId(review.getProduct().getId());
        r.setUserId(review.getUser().getId());
        r.setUserFirstName(review.getUser().getFirstName());
        r.setUserLastName(review.getUser().getLastName());
        r.setRating(review.getRating());
        r.setTitle(review.getTitle());
        r.setComment(review.getComment());
        r.setCreatedAt(review.getCreatedAt());
        return r;
    }
}
