package com.nacho.tpfintech.customerservice.dto;

public record ProductResponseDTO(
        Long id,
        String type,
        String description,
        Long customerId
) {
}
