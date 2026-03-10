package com.example.openFinanceMs.dto.request;

import java.time.LocalDate;
import java.util.List;

public record ConsentRequest(
        String customerId,
        LocalDate expirationDate,
        List<String> permissions) {
}
