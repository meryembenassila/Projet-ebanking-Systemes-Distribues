package org.example.customer_service.repositories;

import org.example.customer_service.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
    Optional<Customer> findByKeycloakId(String keycloakId);
    Optional<Customer> findByEmailIgnoreCase(String email);
}
