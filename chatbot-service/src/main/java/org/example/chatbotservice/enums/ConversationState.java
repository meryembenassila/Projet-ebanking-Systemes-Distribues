package org.example.chatbotservice.enums;

public enum ConversationState {
    START,//Le client peut commencer

    WAITING_AMOUNT,//Le bot attend le montant

    WAITING_DURATION,//Le bot attend la durée

    WAITING_CONFIRMATION//Le bot attend Oui ou Non
}
