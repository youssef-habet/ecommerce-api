package com.marketplace.ecommerce_api.controller;

import com.marketplace.ecommerce_api.dto.SellerCreateDTO;
import com.marketplace.ecommerce_api.dto.SellerResponseDTO;
import com.marketplace.ecommerce_api.dto.SellerUpdateDTO;
import com.marketplace.ecommerce_api.service.SellerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sellers")
public class SellerController {
    private final SellerService sellerService;

    public SellerController(SellerService sellerService) {
        this.sellerService = sellerService;
    }

    @PostMapping
    public ResponseEntity<SellerResponseDTO> createSeller(@Valid @RequestBody SellerCreateDTO dto) {
        SellerResponseDTO created = sellerService.create(dto);
        return ResponseEntity.created(URI.create("/api/v1/sellers/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SellerResponseDTO> getSellerById(@PathVariable UUID id) {
        SellerResponseDTO seller = sellerService.getById(id);
        return ResponseEntity.ok(seller);
    }

    @GetMapping
    public ResponseEntity<List<SellerResponseDTO>> getAllSellers() {
        List<SellerResponseDTO> sellers = sellerService.getAll();
        return ResponseEntity.ok(sellers);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SellerResponseDTO> updateSeller(@PathVariable UUID id, @Valid @RequestBody SellerUpdateDTO dto) {
        SellerResponseDTO updated = sellerService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeller(@PathVariable UUID id) {
        sellerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

