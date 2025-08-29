package com.springdream.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Long id;
    private String title;
    private String shortDescriptor;
    private String brand;
    private String description;
    private String slug;
    private Long categoryId;
    private String categoryName;
    private BigDecimal price;
    private String sku;
    private Integer stockQuantity;
    private String sizes;
    private String colors;
    private String materials;
    private String imageUrl;
    private List<ProductImageDTO> images;
    private Boolean isActive;
    private Boolean isMockup;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}