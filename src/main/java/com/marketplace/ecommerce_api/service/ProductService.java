package com.marketplace.ecommerce_api.service;

import com.marketplace.ecommerce_api.dto.*;
import com.marketplace.ecommerce_api.entity.Product;
import com.marketplace.ecommerce_api.repository.ProductRepository;
import com.marketplace.ecommerce_api.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    // 1. Get list (sorted by createdAt
    public PagedResponseDTO<ProductPreviewDTO> getProducts(
            int page,
            int limit,
            String sortBy,
            String direction,
            String query,
            String category) {

        // 1. Préparer le tri et la pagination [cite: 120, 121]
        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page - 1, limit, sort);

        Page<Product> productPage;

        // 2. Logique de filtrage et recherche [cite: 122, 123]
        if (query != null && !query.isEmpty()) {
            productPage = productRepository.findByNameContainingIgnoreCase(query, pageable);
        } else if (category != null && !category.isEmpty()) {
            productPage = productRepository.findByCategory(category, pageable);
        } else {
            // Par défaut, trié par createdAt comme demandé [cite: 86]
            productPage = productRepository.findAll(pageable);
        }

        // 3. Retourner le format de réponse imposé [cite: 10, 11, 12, 13, 14, 15]
        return PagedResponseDTO.<ProductPreviewDTO>builder()
                .data(productPage.getContent().stream()
                        .map(productMapper::toPreviewDTO)
                        .toList())
                .total(productPage.getTotalElements())
                .page(page)
                .limit(limit)
                .build();
    }

    // 2. Get by id [cite: 87]
    public ProductResponseDTO getProductById(UUID id) {
        return productRepository.findById(id)
                .map(productMapper::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
    }

    // 3. Create [cite: 88]
    public ProductResponseDTO createProduct(ProductCreateDTO dto) {
        Product product = productMapper.toEntity(dto);
        return productMapper.toResponseDTO(productRepository.save(product));
    }

    // 4. Update (Price & Stock allowed, Seller forbidden)
    @Transactional
    public ProductResponseDTO updateProduct(UUID id, ProductUpdateDTO dto) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        // On ne met à jour QUE le prix et le stock
        // Le reste (nom, description, seller) reste inchangé
        if (dto.getPrice() != null) existingProduct.setPrice(dto.getPrice());
        if (dto.getStock() != null) existingProduct.setStock(dto.getStock());

        return productMapper.toResponseDTO(productRepository.save(existingProduct));
    }

    // 5. Delete
    public void deleteProduct(UUID id) {
        productRepository.deleteById(id);
    }
}