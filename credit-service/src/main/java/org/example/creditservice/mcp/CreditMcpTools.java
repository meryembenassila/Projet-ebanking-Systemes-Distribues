package org.example.creditservice.mcp;

import lombok.RequiredArgsConstructor;
import org.example.creditservice.entités.CreditRequest;
import org.example.creditservice.model.CreditRequestToolResponse;
import org.example.creditservice.repositories.CreditRequestRepository; // NOUVEAU
import org.example.creditservice.service.CreditRequestService;
import org.example.creditservice.service.TelegramAccountService; // NOUVEAU
import org.springframework.ai.mcp.annotation.McpMeta;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List; // NOUVEAU

@Component
@RequiredArgsConstructor
public class CreditMcpTools {

    private final CreditRequestService creditRequestService;
    private final TelegramAccountService telegramAccountService; // NOUVEAU
    private final CreditRequestRepository creditRequestRepository; // NOUVEAU

    @McpTool(
            name = "createCreditRequest",
            description = """
            Crée une demande de crédit pour un client E-Bank
            dont le compte Telegram est déjà associé.

            Utiliser cet outil uniquement après que le client
            a explicitement confirmé le récapitulatif de sa demande.

            Le montant doit être positif et la durée doit être
            un nombre de mois positif.
            """
    )
    public CreditRequestToolResponse createCreditRequest(

            @McpToolParam(
                    description = "Montant du crédit demandé en DH",
                    required = true
            )
            BigDecimal amount,

            @McpToolParam(
                    description = "Durée du crédit en mois",
                    required = true
            )
            Integer duration,

            McpMeta meta // MODIFIÉ : remplace le paramètre telegramUserId
    ) {
        String telegramUserId = (String) meta.get("telegramUserId"); // NOUVEAU

        // Log au début : visible même si la suite échoue
        System.out.println(">>> MCP createCreditRequest appelé : amount=" + amount
                + ", duration=" + duration
                + ", telegramUserId=[" + telegramUserId + "]");

        // Cette méthode retrouve le clientId via TelegramAccount
        // puis crée la demande avec le canal TELEGRAM
        CreditRequest creditRequest =
                creditRequestService.createTelegramCreditRequest(
                        amount,
                        duration,
                        telegramUserId
                );

        return CreditRequestToolResponse.builder()
                .reference(creditRequest.getReference())
                .status(creditRequest.getStatus().toString())
                .amount(creditRequest.getAmount())
                .duration(creditRequest.getDuration())
                .message("Votre demande de crédit a été enregistrée avec succès.")
                .build();
    }

    // NOUVEAU : suivi des demandes
    public record CreditStatusView(String reference, BigDecimal amount,
                                   Integer duration, String status, String motif) {}

    @McpTool(
            name = "getMyCreditRequests",
            description = "Donne les demandes de crédit du client connecté et leur statut."
    )
    public List<CreditStatusView> getMyCreditRequests(McpMeta meta) {
        System.out.println(">>> MCP getMyCreditRequests, telegramUserId=" + meta.get("telegramUserId"));
        String telegramUserId = (String) meta.get("telegramUserId");
        String clientId = telegramAccountService.getClientIdByTelegramId(telegramUserId);


        return creditRequestRepository.findByClientId(clientId).stream()
                .map(r -> new CreditStatusView(
                        r.getReference(), r.getAmount(), r.getDuration(),
                        r.getStatus().name(), r.getMotif()))
                .toList();
    }
}