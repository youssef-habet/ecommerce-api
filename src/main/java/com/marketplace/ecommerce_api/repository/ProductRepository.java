package com.marketplace.ecommerce_api.repository;

import com.marketplace.ecommerce_api.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    Page<Product> findByNameContainingIgnoreCase(String query, Pageable pageable);

    Page<Product> findByCategory(String category, Pageable pageable);

}