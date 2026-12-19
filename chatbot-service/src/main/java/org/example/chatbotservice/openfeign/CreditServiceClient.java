package org.example.chatbotservice.openfeign;

import org.example.chatbotservice.model.CreditRequestResponse;
import org.example.chatbotservice.model.TelegramAccountResponse;
import org.example.chatbotservice.model.TelegramCreditRequest;
import org.example.chatbotservice.model.TelegramLinkRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "credit-service")
public interface CreditServiceClient {

    @PostMapping("/credits/telegram/complete-link")
    TelegramAccountResponse completeLink(
            @RequestBody TelegramLinkRequest request
    );

    @PostMapping("/credits/telegram/create")
    CreditRequestResponse createTelegramCredit(
            @RequestBody TelegramCreditRequest request
    );
}
