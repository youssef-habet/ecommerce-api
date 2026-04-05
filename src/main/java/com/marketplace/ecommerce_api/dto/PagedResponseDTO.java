package com.marketplace.ecommerce_api.dto;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class PagedResponseDTO<T> extends RepresentationModel<PagedResponseDTO<T>> {
    private List<T> data;
    private long total;
    private int page;
    private int limit;
}