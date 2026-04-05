package com.marketplace.ecommerce_api.mapper;

import com.marketplace.ecommerce_api.dto.SellerCreateDTO;
import com.marketplace.ecommerce_api.dto.SellerResponseDTO;
import com.marketplace.ecommerce_api.dto.SellerUpdateDTO;
import com.marketplace.ecommerce_api.entity.Seller;

public class SellerMapper {
    public static Seller toEntity(com.marketplace.ecommerce_api.dto.SellerCreateDTO dto) {
        Seller seller = new Seller();
        seller.setStoreName(dto.getStoreName());
        seller.setEmail(dto.getEmail());
        seller.setPhone(dto.getPhone());
        seller.setAddress(dto.getAddress() != null ? dto.getAddress().toEntity() : null);
        seller.setRating(dto.getRating());
        return seller;
    }

    public static SellerResponseDTO toResponseDTO(Seller seller) {
        return new SellerResponseDTO(
                seller.getId(),
                seller.getStoreName(),
                seller.getRating()
        );
    }

    public static void updateEntity(Seller seller, com.marketplace.ecommerce_api.dto.SellerUpdateDTO dto) {
        seller.setStoreName(dto.getStoreName());
        seller.setPhone(dto.getPhone());
        seller.setAddress(dto.getAddressEntity());
    }
}


