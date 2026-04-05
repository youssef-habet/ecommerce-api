package com.marketplace.ecommerce_api.controller;

import com.marketplace.ecommerce_api.dto.PagedResponseDTO;
import com.marketplace.ecommerce_api.dto.ProductCreateDTO;
import com.marketplace.ecommerce_api.dto.ProductPreviewDTO; // Utilisé pour la liste selon le sujet
import com.marketplace.ecommerce_api.dto.ProductResponseDTO;
import com.marketplace.ecommerce_api.dto.ProductUpdateDTO;
import com.marketplace.ecommerce_api.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // GET /api/v1/products - Supporte Pagination, Tri, Filtre et Recherche
    @Operation(summary = "Récupérer tous les produits", description = "Retourne une liste paginée de produits avec support du tri et de la recherche.")
    @ApiResponse(responseCode = "200", description = "Liste récupérée avec succès")
    @GetMapping
    public ResponseEntity<PagedResponseDTO<ProductPreviewDTO>> getAllProducts(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String category
    ) {
        PagedResponseDTO<ProductPreviewDTO> products = productService.getProducts(page, limit, sortBy, direction, q, category);

        return ResponseEntity.ok()
                // Définit une durée de cache de 60 minutes
                .cacheControl(CacheControl.maxAge(60, TimeUnit.MINUTES).cachePublic())
                // Le header ETag sera ajouté automatiquement par le filtre configuré plus haut
                .body(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable UUID id) {
        ProductResponseDTO product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductCreateDTO dto) {
        ProductResponseDTO created = productService.createProduct(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(
            @PathVariable UUID id,
            @Valid @RequestBody ProductUpdateDTO dto) {
        ProductResponseDTO updated = productService.updateProduct(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}