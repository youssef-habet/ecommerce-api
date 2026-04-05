package com.marketplace.ecommerce_api.service;

import com.marketplace.ecommerce_api.dto.OrderCreateDTO;
import com.marketplace.ecommerce_api.dto.OrderResponseDTO;
import com.marketplace.ecommerce_api.dto.OrderStatusUpdateDTO;
import com.marketplace.ecommerce_api.entity.Order;
import com.marketplace.ecommerce_api.entity.Product;
import com.marketplace.ecommerce_api.mapper.OrderMapper;
import com.marketplace.ecommerce_api.repository.OrderRepository;
import com.marketplace.ecommerce_api.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Injecte automatiquement orderRepository, productRepository et orderMapper
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    // Get list
    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(orderMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // Get by customer
    public List<OrderResponseDTO> getOrdersByCustomer(String customerName) {
        return orderRepository.findByCustomerName(customerName).stream()
                .map(orderMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // Create
    @Transactional
    public OrderResponseDTO createOrder(OrderCreateDTO dto) {
        // Récupération des produits depuis la DB via les IDs du DTO
        List<Product> products = productRepository.findAllById(dto.getProducts());

        // Calcul du montant total
        BigDecimal totalAmount = products.stream()
                .map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = orderMapper.toEntity(dto, products, totalAmount);
        Order savedOrder = orderRepository.save(order);

        return orderMapper.toResponseDTO(savedOrder);
    }

    // Update status
    @Transactional
    public OrderResponseDTO updateStatus(UUID id, OrderStatusUpdateDTO dto) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(dto.getStatus());
        return orderMapper.toResponseDTO(orderRepository.save(order));
    }

    // Delete
    public void deleteOrder(UUID id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found");
        }
        orderRepository.deleteById(id);
    }
}