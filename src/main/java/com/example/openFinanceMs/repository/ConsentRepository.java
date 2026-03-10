package com.example.openFinanceMs.repository;

import com.example.openFinanceMs.entity.ConsentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ConsentRepository extends JpaRepository<ConsentEntity, UUID> {
}
