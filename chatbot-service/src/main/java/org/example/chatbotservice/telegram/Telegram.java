package org.example.chatbotservice.telegram;

import feign.FeignException;
import jakarta.annotation.PostConstruct;
import org.example.chatbotservice.agent.EbankIaAgent;
import org.example.chatbotservice.model.TelegramAccountResponse;
import org.example.chatbotservice.service.TelegramLinkService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Component
public class Telegram extends TelegramLongPollingBot {

    @Value("${telegram.token}")
    private String telegramBotToken;

    @Value("${telegram.username}")
    private String telegramBotUsername;

    private final EbankIaAgent aiAgent;
    private final TelegramLinkService telegramLinkService;

    public Telegram(
            @Value("${telegram.token}") String telegramBotToken,
            EbankIaAgent aiAgent,
            TelegramLinkService telegramLinkService) {

        super(telegramBotToken);
        this.telegramBotToken = telegramBotToken;
        this.aiAgent = aiAgent;
        this.telegramLinkService = telegramLinkService;
    }


    @Override
    public String getBotUsername() {
        return telegramBotUsername;
    }

    @PostConstruct
    public void registerTelegramBot() {
        try {
            TelegramBotsApi api =
                    new TelegramBotsApi(DefaultBotSession.class);

            api.registerBot(this);

        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onUpdateReceived(Update update) {

        try {
            if (!update.hasMessage() ||
                    !update.getMessage().hasText()) {
                return;
            }

            String messageText =
                    update.getMessage().getText().trim();

            Long chatId =
                    update.getMessage().getChatId();

            // Identifiant réel de l'utilisateur Telegram
            Long telegramUserId =
                    update.getMessage().getFrom().getId();

            sendTyping(chatId);

            // 1. Gestion de l'association du compte
            if (messageText.startsWith("/start")) {

                handleStartCommand(
                        chatId,
                        telegramUserId,
                        messageText
                );

                return;
            }

            // 2. Conversation habituelle avec l'agent IA
            String answer = aiAgent.chatTelegram(telegramUserId.toString(), messageText);

            sendText(chatId, answer);

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    // Méthode pour associer le compte Telegram
    private void handleStartCommand(
            Long chatId,
            Long telegramUserId,
            String messageText) {

        String[] parts = messageText.split("\\s+");

        // Vérifier la présence du token
        if (parts.length < 2) {

            sendText(chatId,
                    "Bienvenue sur E-Bank !\n\n" +
                            "Pour associer votre compte Telegram, " +
                            "veuillez générer un lien depuis votre application E-Bank.");

            return;
        }

        String token = parts[1];

        try {

            // Appel de Credit-Service via OpenFeign
            TelegramAccountResponse response =
                    telegramLinkService.completeLink(
                            token,
                            telegramUserId.toString()
                    );

            sendText(chatId,
                    "Votre compte Telegram a été associé avec succès !\n\n" +
                            "Vous pouvez maintenant effectuer vos demandes de crédit " +
                            "depuis Telegram.");

        } catch (FeignException.Conflict e) {

            sendText(chatId,
                    "Ce compte Telegram ou ce compte E-Bank est déjà associé.");

        } catch (FeignException.NotFound e) {

            sendText(chatId,
                    "Votre lien est invalide ou expiré.\n" +
                            "Veuillez générer un nouveau lien depuis E-Bank.");

        } catch (FeignException e) {

            e.printStackTrace();

            sendText(chatId,
                    "Erreur lors de l'association avec E-Bank. Veuillez réessayer.");

        } catch (Exception e) {

            e.printStackTrace();

            sendText(chatId,
                    "Une erreur inattendue est survenue.");
        }
    }

    private void sendTyping(Long chatId) {

        SendChatAction action = new SendChatAction();

        action.setChatId(chatId.toString());
        action.setAction(ActionType.TYPING);

        try {
            execute(action);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    private void sendText(Long chatId, String text) {

        SendMessage message = new SendMessage();

        message.setChatId(chatId.toString());
        message.setText(text);

        try {
            execute(message);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
}
