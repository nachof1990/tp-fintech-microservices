package com.nacho.tpfintech.productservice.dto;

public record ProductRequestDTO(
        String type,
        String description,
        Long customerId
) {
}