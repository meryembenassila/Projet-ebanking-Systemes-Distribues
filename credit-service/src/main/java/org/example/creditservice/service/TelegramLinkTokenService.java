package org.example.creditservice.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.creditservice.entités.TelegramAccount;
import org.example.creditservice.entités.TelegramLinkToken;
import org.example.creditservice.repositories.TelegramLinkTokenRepository;
import org.example.creditservice.service.TelegramAccountService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@AllArgsConstructor
public class TelegramLinkTokenService {

    private final TelegramLinkTokenRepository repository;
    private final TelegramAccountService telegramAccountService;

    // Génération du token
    public TelegramLinkToken generateToken(String clientId) {

        String token = UUID.randomUUID().toString();

        TelegramLinkToken linkToken = TelegramLinkToken.builder()
                .token(token)
                .clientId(clientId)
                .expirationDate(LocalDateTime.now().plusMinutes(5))
                .used(false)
                .build();

        return repository.save(linkToken);
    }

    // Vérification du token et association du compte Telegram
    @Transactional
    public TelegramAccount validateAndLink(
            String token,
            String telegramUserId) {

        // 1. Rechercher le token
        TelegramLinkToken linkToken = repository.findByToken(token)
                .orElseThrow(() -> new RuntimeException(
                        "Token invalide"));

        // 2. Token déjà utilisé : accepté seulement pour le même Telegram et le même client
        if (linkToken.isUsed()) {
            if (telegramAccountService.getClientIdByTelegramId(telegramUserId)
                    .equals(linkToken.getClientId())) {
                // l'association existe déjà : linkAccount la renvoie sans rien créer
                return telegramAccountService.linkAccount(telegramUserId, linkToken.getClientId());
            }
            throw new RuntimeException("Ce token a déjà été utilisé");
        }

        // 3. Vérifier l'expiration
        if (linkToken.getExpirationDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException(
                    "Ce token a expiré");
        }

        // 4. Récupérer le client associé au token
        String clientId = linkToken.getClientId();

        // 5. Créer l'association Telegram / E-Bank
        TelegramAccount account =
                telegramAccountService.linkAccount(
                        telegramUserId,
                        clientId
                );

        // 6. Marquer le token comme utilisé
        linkToken.setUsed(true);
        repository.save(linkToken);

        return account;
    }



}
