package org.example.creditservice.service;

import lombok.AllArgsConstructor;
import org.example.creditservice.entités.TelegramAccount;
import org.example.creditservice.repositories.TelegramAccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class TelegramAccountService {

    private final TelegramAccountRepository repository;
    public TelegramAccount linkAccount(String telegramUserId, String clientId) {
        var existing = repository.findByTelegramUserId(telegramUserId);

        if (existing.isPresent()) {
            // même Telegram et même client : ce n'est pas une erreur
            if (existing.get().getClientId().equals(clientId)) {
                return existing.get();
            }
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ce compte Telegram est associé à un autre client");
        }

        if (repository.findByClientId(clientId).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ce client possède déjà un autre compte Telegram");
        }

        return repository.save(TelegramAccount.builder()
                .telegramUserId(telegramUserId)
                .clientId(clientId)
                .linkedAt(LocalDateTime.now())
                .build());
    }
    public String getClientIdByTelegramId(String telegramUserId) {
        return repository.findByTelegramUserId(telegramUserId)
                .map(TelegramAccount::getClientId)
                .orElseThrow(() -> new RuntimeException("Compte Telegram non associé"));
    }
}
