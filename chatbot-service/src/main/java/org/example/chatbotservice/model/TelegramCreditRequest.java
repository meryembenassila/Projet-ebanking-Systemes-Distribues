package org.example.chatbotservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TelegramCreditRequest {

    private BigDecimal amount;
    private Integer duration;
    private String telegramUserId;
}