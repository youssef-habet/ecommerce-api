package com.marketplace.ecommerce_api.dto;

import com.marketplace.ecommerce_api.entity.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderStatusUpdateDTO {
    @NotNull(message = "Order status is required")
    private OrderStatus status;
}

