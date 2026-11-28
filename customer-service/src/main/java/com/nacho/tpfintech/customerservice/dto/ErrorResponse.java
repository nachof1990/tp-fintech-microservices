package com.nacho.tpfintech.customerservice.dto;

public record ErrorResponse(
        int status,
        String message
) {
}
