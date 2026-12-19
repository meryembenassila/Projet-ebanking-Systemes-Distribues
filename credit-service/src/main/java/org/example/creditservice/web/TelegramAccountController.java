package org.example.creditservice.web;

import lombok.AllArgsConstructor;
import org.example.creditservice.entités.CreditRequest;
import org.example.creditservice.entités.TelegramAccount;
import org.example.creditservice.entités.TelegramLinkToken;
import org.example.creditservice.model.TelegramCreditRequest;
import org.example.creditservice.model.TelegramLinkRequest;
import org.example.creditservice.service.CreditRequestService;
import org.example.creditservice.service.TelegramAccountService;
import org.example.creditservice.service.TelegramLinkTokenService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/credits/telegram")
@AllArgsConstructor
@CrossOrigin("*")
public class TelegramAccountController {

    private final TelegramAccountService telegramAccountService;
    private final TelegramLinkTokenService tokenService;
    private CreditRequestService creditRequestService;

    @PostMapping("/link")
    public TelegramAccount linkAccount(
            @RequestParam String telegramUserId,
            @RequestParam String clientId) {

        return telegramAccountService.linkAccount(
                telegramUserId,
                clientId
        );
    }

    @PostMapping("/link-token")
    public Map<String, Object> generateLinkToken(
            @RequestBody Map<String, String> request) {

        String clientId = request.get("clientId");

        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException(
                    "Client ID obligatoire");
        }

        TelegramLinkToken token =
                tokenService.generateToken(clientId);

        return Map.of(
                "token", token.getToken(),
                "expiresAt", token.getExpirationDate()
        );
    }

    // Finaliser l'association depuis le bot Telegram
    @PostMapping("/complete-link")
    public TelegramAccount completeLink(
            @RequestBody TelegramLinkRequest request) {

        return tokenService.validateAndLink(
                request.getToken(),
                request.getTelegramUserId()
        );
    }
    @PreAuthorize("hasRole('CLIENT')")
    @PostMapping("/create")
    public CreditRequest createCreditRequest(
            @RequestBody TelegramCreditRequest request) {

        return creditRequestService.createTelegramCreditRequest(
                request.getAmount(),
                request.getDuration(),
                request.getTelegramUserId()
        );
    }
}