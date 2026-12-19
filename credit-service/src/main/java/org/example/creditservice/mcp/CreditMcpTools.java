package org.example.creditservice.mcp;

import lombok.RequiredArgsConstructor;
import org.example.creditservice.entités.CreditRequest;
import org.example.creditservice.model.CreditRequestToolResponse;
import org.example.creditservice.service.CreditRequestService;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class CreditMcpTools {

    private final CreditRequestService creditRequestService;

    @McpTool(
            name = "createCreditRequest",
            description = """
            Crée une demande de crédit pour un client E-Bank
            dont le compte Telegram est déjà associé.

            Utiliser cet outil uniquement après que le client
            a explicitement confirmé le récapitulatif de sa demande.

            Le montant doit être positif et la durée doit être
            un nombre de mois positif.

            Le telegramUserId est fourni dans le contexte de la conversation.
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

            @McpToolParam(
                    description = "Identifiant Telegram du client (fourni dans le contexte)",
                    required = true
            )
            String telegramUserId
    ) {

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
}