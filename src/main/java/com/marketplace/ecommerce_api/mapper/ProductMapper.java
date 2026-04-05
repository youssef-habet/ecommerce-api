package com.marketplace.ecommerce_api.mapper;

import com.marketplace.ecommerce_api.dto.ProductCreateDTO;
import com.marketplace.ecommerce_api.dto.ProductPreviewDTO;
import com.marketplace.ecommerce_api.dto.ProductResponseDTO;
import com.marketplace.ecommerce_api.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.UUID;

@Component
public class ProductMapper {
    @Autowired
    private MessageSource messageSource;

    // ProductCreateDTO → Product
    public static Product toEntity(ProductCreateDTO dto) {
        if (dto == null) return null;
        return Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .currency(dto.getCurrency())
                .stock(dto.getStock())
                .category(dto.getCategory())
                .build();
    }

    // Product → ProductCreateDTO
    public static ProductCreateDTO toCreateDTO(Product entity) {
        if (entity == null) return null;
        return ProductCreateDTO.builder()
                .name(entity.getName())
                .description(entity.getDescription())
                .price(entity.getPrice())
                .currency(entity.getCurrency())
                .stock(entity.getStock())
                .category(entity.getCategory())
                .build();
    }

    // Product → ProductResponseDTO


    // Dans ProductMapper.java
    public ProductResponseDTO toResponseDTO(Product product) {
        Locale locale = LocaleContextHolder.getLocale();
        String pattern = messageSource.getMessage("date.format", null, "yyyy-MM-dd", locale);

        return ProductResponseDTO.builder()
                .id(product.getId().toString())
                .name(product.getName())
                .createdAt(product.getCreatedAt().format(DateTimeFormatter.ofPattern(pattern)))
                .price(product.getPrice())
                .build();
    }

    // ProductResponseDTO → Product
    public static Product fromResponseDTO(ProductResponseDTO dto) {
        if (dto == null) return null;
        return Product.builder()
                .id(UUID.fromString(dto.getId()))
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .currency(dto.getCurrency())
                .stock(dto.getStock())
                .category(dto.getCategory())
                .createdAt(LocalDateTime.parse(dto.getCreatedAt()))
                .build();
    }

    // Product → ProductPreviewDTO
    public ProductPreviewDTO toPreviewDTO(Product entity) {
        if (entity == null) return null;
        return ProductPreviewDTO.builder()
                .id(String.valueOf(entity.getId()))
                .name(entity.getName())
                .price(entity.getPrice())
                .currency(entity.getCurrency())
                .build();
    }

    // ProductPreviewDTO → Product
    public static Product fromPreviewDTO(ProductPreviewDTO dto) {
        if (dto == null) return null;
        return Product.builder()
                .id(UUID.fromString(dto.getId()))
                .name(dto.getName())
                .price(dto.getPrice())
                .currency(dto.getCurrency())
                .build();
    }
}

