package com.example.openFinanceMs.dto.response;

public record ConsentResponse(
        String customerId,
        String expirationDate,
        String status,
        String permissions) {
}
