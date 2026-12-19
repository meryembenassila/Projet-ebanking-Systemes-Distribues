package org.example.creditservice.service;

import lombok.AllArgsConstructor;
import org.example.creditservice.entités.TelegramAccount;
import org.example.creditservice.repositories.TelegramAccountRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class TelegramAccountService {

    private final TelegramAccountRepository repository;

    public TelegramAccount linkAccount(
            String telegramUserId,
            String clientId) {

        if (repository.findByTelegramUserId(telegramUserId)
                .isPresent()) {
            throw new RuntimeException(
                    "Ce compte Telegram est déjà associé");
        }

        if (repository.findByClientId(clientId).isPresent()) {
            throw new RuntimeException(
                    "Ce client possède déjà un compte Telegram");
        }

        TelegramAccount account = TelegramAccount.builder()
                .telegramUserId(telegramUserId)
                .clientId(clientId)
                .linkedAt(LocalDateTime.now())
                .build();

        return repository.save(account);
    }

    public String getClientIdByTelegramId(
            String telegramUserId) {

        return repository.findByTelegramUserId(telegramUserId)
                .map(TelegramAccount::getClientId)
                .orElseThrow(() -> new RuntimeException(
                        "Compte Telegram non associé"));
    }
}
