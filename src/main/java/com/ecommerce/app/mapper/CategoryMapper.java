package com.ecommerce.app.mapper;

import com.ecommerce.app.dto.response.CategoryResponse;
import com.ecommerce.app.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryResponse toResponse(Category category) {
        if (category == null) return null;
        CategoryResponse r = new CategoryResponse();
        r.setId(category.getId());
        r.setName(category.getName());
        r.setDescription(category.getDescription());
        r.setImageUrl(category.getImageUrl());
        return r;
    }
}
