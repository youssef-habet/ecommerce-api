package com.marketplace.ecommerce_api.service;

import com.marketplace.ecommerce_api.dto.SellerCreateDTO;
import com.marketplace.ecommerce_api.dto.SellerResponseDTO;
import com.marketplace.ecommerce_api.dto.SellerUpdateDTO;
import com.marketplace.ecommerce_api.entity.Seller;
import com.marketplace.ecommerce_api.exception.ResourceNotFoundException;
import com.marketplace.ecommerce_api.mapper.SellerMapper;
import com.marketplace.ecommerce_api.repository.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SellerService {
    private final SellerRepository sellerRepository;
    private final SellerMapper sellerMapper;

    @Autowired
    public SellerService(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
        this.sellerMapper = new SellerMapper();
    }

    public SellerResponseDTO create(SellerCreateDTO dto) {
        if (sellerRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        Seller seller = SellerMapper.toEntity(dto);
        Seller saved = sellerRepository.save(seller);
        return SellerMapper.toResponseDTO(saved);
    }

    public SellerResponseDTO getById(UUID id) {
        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seller not found"));
        return SellerMapper.toResponseDTO(seller);
    }

    public List<SellerResponseDTO> getAll() {
        return sellerRepository.findAll().stream()
                .map(SellerMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public SellerResponseDTO update(UUID id, SellerUpdateDTO dto) {
        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seller not found"));
        SellerMapper.updateEntity(seller, dto);
        Seller updated = sellerRepository.save(seller);
        return SellerMapper.toResponseDTO(updated);
    }

    public void delete(UUID id) {
        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seller not found"));
        sellerRepository.delete(seller);
    }
}

