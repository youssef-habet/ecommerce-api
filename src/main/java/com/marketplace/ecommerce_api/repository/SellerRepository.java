package com.marketplace.ecommerce_api.repository;

import com.marketplace.ecommerce_api.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SellerRepository extends JpaRepository<Seller, UUID> {
    Optional<Seller> findByEmail(String email);
    boolean existsByEmail(String email);
}
