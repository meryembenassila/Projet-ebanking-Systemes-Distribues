package org.example.chatbotservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TelegramAccountResponse {

    private Long id;

    private String telegramUserId;

    private String clientId;

    private LocalDateTime linkedAt;
}