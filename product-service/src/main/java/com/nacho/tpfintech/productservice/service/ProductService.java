package com.nacho.tpfintech.productservice.service;

import com.nacho.tpfintech.productservice.dto.ProductRequestDTO;
import com.nacho.tpfintech.productservice.dto.ProductResponseDTO;
import com.nacho.tpfintech.productservice.entity.Product;
import com.nacho.tpfintech.productservice.mapper.ProductMapper;
import com.nacho.tpfintech.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponseDTO create(ProductRequestDTO request) {
        Product product = mapper.toEntity(request);
        Product savedProduct = repository.save(product);
        return mapper.toResponse(savedProduct);
    }

    public List<ProductResponseDTO> findByCustomerId(Long customerId) {
        return repository.findByCustomerId(customerId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
