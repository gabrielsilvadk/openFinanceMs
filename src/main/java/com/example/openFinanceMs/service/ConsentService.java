package com.example.openFinanceMs.service;

import com.example.openFinanceMs.dto.request.ConsentRequest;
import com.example.openFinanceMs.entity.ConsentEntity;
import com.example.openFinanceMs.repository.ConsentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ConsentService {

    @Autowired
    private ConsentRepository consentRepository;

    public ConsentEntity createConsent(@org.checkerframework.checker.nullness.qual.MonotonicNonNull ConsentRequest consentRequest) {
        if (consentRequest.expirationDate().isBefore(LocalDate.now())) {
            // Lançaremos uma exceção mais específica em um passo futuro
            throw new IllegalArgumentException("Expiration date cannot be in the past");
        }

        ConsentEntity consentEntity = new ConsentEntity();
        consentEntity.setCustomerId(consentRequest.customerId());
        consentEntity.setExpirationDate(consentRequest.expirationDate());
        consentEntity.setPermissions(consentRequest.permissions());
        // O status será definido por @PrePersist na entidade

        return consentRepository.save(consentEntity);
    }
}
