package org.example.creditservice.repositories;

import org.example.creditservice.entités.TelegramAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TelegramAccountRepository
        extends JpaRepository<TelegramAccount, Long> {

    Optional<TelegramAccount> findByTelegramUserId(
            String telegramUserId);

    Optional<TelegramAccount> findByClientId(
            String clientId);
}
