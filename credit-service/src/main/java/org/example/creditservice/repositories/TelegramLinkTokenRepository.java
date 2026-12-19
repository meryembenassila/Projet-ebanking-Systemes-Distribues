package org.example.creditservice.repositories;

import org.example.creditservice.entités.TelegramLinkToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface TelegramLinkTokenRepository
        extends JpaRepository<TelegramLinkToken, Long> {

    Optional<TelegramLinkToken> findByToken(String token);
}