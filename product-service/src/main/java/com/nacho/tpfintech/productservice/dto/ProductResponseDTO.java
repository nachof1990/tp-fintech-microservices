package com.nacho.tpfintech.productservice.dto;

public record ProductResponseDTO(
        Long id,
        String type,
        String description,
        Long customerId
) {
}
