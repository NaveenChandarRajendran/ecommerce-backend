package com.ecommerce.app.mapper;

import com.ecommerce.app.dto.response.ProductImageResponse;
import com.ecommerce.app.dto.response.ProductResponse;
import com.ecommerce.app.entity.Product;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ProductMapper {

    private final CategoryMapper categoryMapper;

    public ProductMapper(CategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    public ProductResponse toResponse(Product product) {
        if (product == null) return null;
        ProductResponse r = new ProductResponse();
        r.setId(product.getId());
        r.setName(product.getName());
        r.setDescription(product.getDescription());
        r.setPrice(product.getPrice());
        r.setSalePrice(product.getSalePrice());
        r.setStock(product.getStock());
        r.setImageUrl(product.getImageUrl());
        r.setSku(product.getSku());
        r.setActive(product.isActive());
        r.setCreatedAt(product.getCreatedAt());
        r.setUpdatedAt(product.getUpdatedAt());
        r.setCategory(categoryMapper.toResponse(product.getCategory()));
        if (product.getImages() != null) {
            r.setImages(product.getImages().stream().map(img -> {
                ProductImageResponse ir = new ProductImageResponse();
                ir.setId(img.getId());
                ir.setImageUrl(img.getImageUrl());
                ir.setAltText(img.getAltText());
                ir.setSortOrder(img.getSortOrder());
                return ir;
            }).collect(Collectors.toList()));
        }
        return r;
    }
}
