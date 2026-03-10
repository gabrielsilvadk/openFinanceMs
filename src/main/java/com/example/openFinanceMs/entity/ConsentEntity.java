package com.example.openFinanceMs.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tb_consent")
public class ConsentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String customerId;
    private LocalDate expirationDate;
    private String status;

    @ElementCollection
    private List<String> permissions;
}
