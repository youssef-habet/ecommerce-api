package com.marketplace.ecommerce_api.controller;

import com.marketplace.ecommerce_api.dto.OrderCreateDTO;
import com.marketplace.ecommerce_api.dto.OrderResponseDTO;
import com.marketplace.ecommerce_api.dto.OrderStatusUpdateDTO;
import com.marketplace.ecommerce_api.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // GET /api/v1/orders - Liste de toutes les commandes [cite: 97]
    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // GET /api/v1/orders/customer/{name} - Filtrer par client [cite: 99]
    @GetMapping("/customer/{customerName}")
    public ResponseEntity<List<OrderResponseDTO>> getByCustomer(@PathVariable String customerName) {
        return ResponseEntity.ok(orderService.getOrdersByCustomer(customerName));
    }

    // POST /api/v1/orders - Créer une commande [cite: 100]
    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(@Valid @RequestBody OrderCreateDTO dto) {
        return new ResponseEntity<>(orderService.createOrder(dto), HttpStatus.CREATED);
    }

    // PATCH /api/v1/orders/{id}/status - Mettre à jour le statut [cite: 101]
    @PatchMapping("/{id}/status")
    public ResponseEntity<OrderResponseDTO> updateStatus(
            @PathVariable UUID id,
            @Valid @RequestBody OrderStatusUpdateDTO dto) {
        return ResponseEntity.ok(orderService.updateStatus(id, dto));
    }

    // DELETE /api/v1/orders/{id} - Supprimer une commande [cite: 102]
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable UUID id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}