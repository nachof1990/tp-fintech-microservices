package com.nacho.tpfintech.productservice.mapper;

import com.nacho.tpfintech.productservice.dto.ProductRequestDTO;
import com.nacho.tpfintech.productservice.dto.ProductResponseDTO;
import com.nacho.tpfintech.productservice.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequestDTO dto) {
        Product product = new Product();
        product.setType(dto.type());
        product.setDescription(dto.description());
        product.setCustomerId(dto.customerId());
        return product;
    }

    public ProductResponseDTO toResponse(Product product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getType(),
                product.getDescription(),
                product.getCustomerId()
        );
    }
}
