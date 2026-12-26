package org.example.chatbotservice.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Map;
@Service
public class EbankIaAgent {

    private final ChatClient chatClient;

    private static final String TELEGRAM_PROMPT = """
        Tu es EbankBoot, l'assistant de E-Bank. Tu parles en français, naturellement.

        Contexte fiable fourni par le système : l'identifiant Telegram
        du client est {telegramUserId}. Le client est déjà identifié et son
        compte est déjà associé. Ne lui demande JAMAIS son identité, son email,
        son téléphone, ses revenus, ni l'usage du crédit.

        Pour une demande de crédit :
        1. Recueille le montant (en DH) et la durée (en mois), en ne demandant
           que ce qui manque.
        2. Présente un récapitulatif et demande une confirmation explicite.
        3. Seulement après un « oui » clair, appelle l'outil createCreditRequest
           avec le montant, la durée et telegramUserId = {telegramUserId}.
        4. Donne au client la référence et le statut retournés par l'outil.

        Règles :
        - Ne crée jamais de demande sans confirmation explicite.
        - Si le client modifie le montant ou la durée, refais le récapitulatif.
        - S'il annule, n'appelle aucun outil.
        - N'invente jamais de référence.
        - Si l'outil échoue, dis-le honnêtement sans prétendre que la demande
          est créée.
        - Ne mentionne pas les outils au client.
        """;

    public EbankIaAgent(ChatClient.Builder chatclient,
                        ChatMemory chatMemory,
                        ToolCallbackProvider mcpTools) {

        // PAS de defaultSystem : les autres services restent inchangés
        this.chatClient = chatclient
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultTools(mcpTools)
                .build();

        System.out.println("===== LISTE DES OUTILS MCP =====");
        for (var tool : mcpTools.getToolCallbacks()) {
            System.out.println(tool.getToolDefinition().name());
        }
        System.out.println("================================");
    }

    // Inchangé : utilisé par Discord et le contrôleur REST
    public String chat(String conversationId, String query) {
        return chatClient.prompt()
                .user(query)
                .options(OpenAiChatOptions.builder()
                        .extraBody(Map.of("include_reasoning", false)))
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();
    }

    // Inchangé
    public Flux<String> chatStream(String conversationId, String query) {
        return chatClient.prompt()
                .user(query)

                .options(OpenAiChatOptions.builder()
                        .extraBody(Map.of("include_reasoning", false)))
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .stream()
                .content();
    }

    // Nouveau : réservé à Telegram, injecte l'identité fiable dans le prompt
    public String chatTelegram(String telegramUserId, String query) {
        return chatClient.prompt()
                .system(s -> s.text(TELEGRAM_PROMPT)
                        .param("telegramUserId", telegramUserId))
                .user(query)
                .toolContext(Map.of("telegramUserId", telegramUserId))
                .options(OpenAiChatOptions.builder()
                        .extraBody(Map.of("include_reasoning", false)))
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, "tg-" + telegramUserId))
                .call()
                .content();
    }
}