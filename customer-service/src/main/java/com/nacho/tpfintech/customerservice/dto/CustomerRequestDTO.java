package com.nacho.tpfintech.customerservice.dto;

import java.math.BigDecimal;

public record CustomerRequestDTO(
        String name,
        String document,
        String email,
        BigDecimal balance
) {
}
