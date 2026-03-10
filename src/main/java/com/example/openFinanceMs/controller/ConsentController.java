package com.example.openFinanceMs.controller;

import com.example.openFinanceMs.dto.request.ConsentRequest;
import com.example.openFinanceMs.entity.ConsentEntity;
import com.example.openFinanceMs.service.ConsentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/consents")
public class ConsentController {

    @Autowired
    private ConsentService consentService;

    @PostMapping
    public ResponseEntity<ConsentEntity> createConsent(@RequestBody ConsentRequest consentRequest) {
        ConsentEntity createdConsent = consentService.createConsent(consentRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdConsent);
    }
}
