package com.marketplace.ecommerce_api.dto;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class ProductResponseDTO extends RepresentationModel<ProductResponseDTO> {
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private String currency;
    private Integer stock;
    private String category;
    private List<String> images;
    private String createdAt;
}