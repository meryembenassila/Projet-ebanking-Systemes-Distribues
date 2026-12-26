package org.example.creditservice.web;

import lombok.AllArgsConstructor;
import org.example.creditservice.entités.CreditRequest;
import org.example.creditservice.entités.TelegramAccount;
import org.example.creditservice.entités.TelegramLinkToken;
import org.example.creditservice.model.TelegramCreditRequest;
import org.example.creditservice.model.TelegramLinkRequest;
import org.example.creditservice.resclients.CustomerRestClient;
import org.example.creditservice.service.CreditRequestService;
import org.example.creditservice.service.TelegramAccountService;
import org.example.creditservice.service.TelegramLinkTokenService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@RestController
@RequestMapping("/credits/telegram")
@AllArgsConstructor
public class TelegramAccountController {
    private final TelegramLinkTokenService tokenService;
    private final CustomerRestClient customerRestClient;

    @PreAuthorize("hasAuthority('CLIENT')")
    @PostMapping("/link-token")
    public Map<String, Object> generateLinkToken() {
        String clientId = customerRestClient.me().getId().toString();
        TelegramLinkToken token = tokenService.generateToken(clientId);
        return Map.of("token", token.getToken(),
                "expiresAt", token.getExpirationDate());
    }

    @PostMapping("/complete-link")
    public TelegramAccount completeLink(@RequestBody TelegramLinkRequest request) {
        return tokenService.validateAndLink(request.getToken(), request.getTelegramUserId());
    }
}