package com.example.openFinanceMs.dto.request;

import java.util.List;

public record ConsentRequest(
        String customerId,
        String expirationDate,
        List<String> permissions) {

}
