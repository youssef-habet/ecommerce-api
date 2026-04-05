package com.marketplace.ecommerce_api.dto;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class ProductPreviewDTO extends RepresentationModel<ProductPreviewDTO> {
    private String id;
    private String name;
    private BigDecimal price;
    private String category;
    private String currency;
}