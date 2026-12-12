package org.example.creditservice.repositories;

import org.example.creditservice.entités.CreditRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CreditRequestRepository extends JpaRepository<CreditRequest,String> {
    Optional<CreditRequest> findByReference(String reference);
    boolean existsByReference(String reference);
    List<CreditRequest> findByClientId(String clientId);

}
