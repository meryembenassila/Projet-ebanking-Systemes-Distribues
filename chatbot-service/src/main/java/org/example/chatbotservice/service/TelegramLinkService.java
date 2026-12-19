package org.example.chatbotservice.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.chatbotservice.model.TelegramAccountResponse;
import org.example.chatbotservice.model.TelegramLinkRequest;
import org.example.chatbotservice.openfeign.CreditServiceClient;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TelegramLinkService {

    private final CreditServiceClient creditServiceClient;

    public TelegramAccountResponse completeLink(
            String token,
            String telegramUserId) {

        TelegramLinkRequest request =
                new TelegramLinkRequest(token, telegramUserId);

        return creditServiceClient.completeLink(request);
    }
}