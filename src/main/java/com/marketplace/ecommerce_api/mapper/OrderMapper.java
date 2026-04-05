package com.marketplace.ecommerce_api.mapper;

import com.marketplace.ecommerce_api.dto.OrderResponseDTO;
import com.marketplace.ecommerce_api.dto.OrderCreateDTO;
import com.marketplace.ecommerce_api.dto.ProductPreviewDTO;
import com.marketplace.ecommerce_api.entity.Order;
import com.marketplace.ecommerce_api.entity.OrderStatus;
import com.marketplace.ecommerce_api.entity.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    // Vers DTO de réponse (Sortie API)
    public OrderResponseDTO toResponseDTO(Order order) {
        if (order == null) return null;

        return OrderResponseDTO.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .products(order.getProducts().stream()
                        .map(this::toProductPreviewDTO)
                        .collect(Collectors.toList()))
                .build();
    }

    // Vers Entité (Entrée API pour création)
    public Order toEntity(OrderCreateDTO dto, List<Product> products, BigDecimal totalAmount) {
        Order order = new Order();
        order.setCustomerName(dto.getCustomerName());
        order.setShippingAddress(dto.getShippingAddress().toEntity()); // Assumé Address est un objet imbriqué
        order.setProducts(products);
        order.setTotalAmount(totalAmount);
        order.setStatus(OrderStatus.valueOf("pending")); // Statut par défaut
        return order;
    }

    // Mapping interne pour la liste de produits
    private ProductPreviewDTO toProductPreviewDTO(Product product) {
        return ProductPreviewDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .category(product.getCategory())
                .build();
    }
}