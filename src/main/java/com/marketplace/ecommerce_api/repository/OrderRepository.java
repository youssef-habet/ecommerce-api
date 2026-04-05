package com.marketplace.ecommerce_api.repository;

import com.marketplace.ecommerce_api.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {

    // Trouver les commandes par nom de client [cite: 99]
    List<Order> findByCustomerName(String customerName);

    // Trouver les commandes contenant un produit spécifique [cite: 98]
    // Cette requête suppose une relation ManyToMany ou OneToMany avec Product
    @Query("SELECT o FROM Order o JOIN o.products p WHERE p.id = :productId")
    List<Order> findByProductId(@Param("productId") UUID productId);
}