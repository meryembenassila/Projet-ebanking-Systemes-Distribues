package org.example.creditservice.service;


import lombok.AllArgsConstructor;
import org.example.creditservice.entités.CreditRequest;
import org.example.creditservice.entités.TelegramAccount;
import org.example.creditservice.enums.CreditChannel;
import org.example.creditservice.enums.CreditStatus;
import org.example.creditservice.events.CreditEventPublisher;
import org.example.creditservice.model.Client;
import org.example.creditservice.repositories.CreditRequestRepository;
import org.example.creditservice.repositories.TelegramAccountRepository;
import org.example.creditservice.resclients.CustomerRestClient;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@AllArgsConstructor
@Transactional
public class CreditRequestService {

    private CreditRequestRepository creditRequestRepository;
    private CustomerRestClient customerRestClient;
    private TelegramAccountRepository telegramAccountRepository;
    private CreditEventPublisher creditEventPublisher;





    public CreditRequest createCreditRequest(
            BigDecimal amount,
            Integer duration,
            String clientId,
            CreditChannel channel) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Le montant doit être supérieur à zéro");
        }

        if (duration == null || duration <= 0) {
            throw new IllegalArgumentException(
                    "La durée doit être supérieure à zéro");
        }

        CreditRequest creditRequest = CreditRequest.builder()
                .reference(UUID.randomUUID().toString()  )
                .amount(amount)
                .duration(duration)
                .status(CreditStatus.EN_ATTENTE)
                .submissionDate(LocalDateTime.now())
                .clientId(clientId)
                .channel(channel)
                .build();
        creditEventPublisher.publishCreated(creditRequestRepository.save(creditRequest));
        return creditRequestRepository.save(creditRequest);
    }


    public List<CreditRequest> getAllCreditRequests() {

        List<CreditRequest> requests =
                creditRequestRepository.findAll();

        requests.forEach(request -> {
            Client client = customerRestClient
                    .getClientById(request.getClientId());

            request.setClient(client);
        });

        return requests;
    }


    public List<CreditRequest> getCreditRequestsByClientId(
            String clientId) {

        List<CreditRequest> requests =
                creditRequestRepository.findByClientId(clientId);

        requests.forEach(request -> {
            Client client = customerRestClient
                    .getClientById(request.getClientId());

            request.setClient(client);
        });

        return requests;
    }


    public CreditRequest getCreditRequestByReference(
            String reference) {

        CreditRequest request = creditRequestRepository
                .findByReference(reference)
                .orElseThrow(() -> new RuntimeException(
                        "Demande de crédit introuvable"));



        return request;
    }



    // 7. Accepter ou refuser une demande
    public CreditRequest makeDecision(
            String reference,
            CreditStatus status,
            String motif) {

        CreditRequest request = creditRequestRepository
                .findByReference(reference)
                .orElseThrow(() -> new RuntimeException(
                        "Demande de crédit introuvable"));

        if (request.getStatus() != CreditStatus.EN_ATTENTE) {
            throw new IllegalStateException(
                    "Cette demande a déjà été traitée");
        }

        if (status != CreditStatus.ACCEPTEE &&
                status != CreditStatus.REFUSEE) {

            throw new IllegalArgumentException(
                    "Décision invalide");
        }

        if (motif == null || motif.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le motif de décision est obligatoire");
        }

        request.setStatus(status);
        request.setMotif(motif);
        request.setDecisionDate(LocalDateTime.now());
        creditEventPublisher.publishDecision(creditRequestRepository.save(request));
        return creditRequestRepository.save(request);
    }


    public Map<String, Object> getDashboardStatistics(
            LocalDate startDate,
            LocalDate endDate) {

        List<CreditRequest> requests;

        // Récupérer toutes les demandes ou filtrer par période
        if (startDate == null && endDate == null) {

            requests = creditRequestRepository.findAll();

        } else {

            if (startDate == null || endDate == null) {
                throw new IllegalArgumentException(
                        "Les deux dates sont obligatoires."
                );
            }

            if (endDate.isBefore(startDate)) {
                throw new IllegalArgumentException(
                        "La date de fin doit être supérieure à la date de début."
                );
            }

            LocalDateTime start = startDate.atStartOfDay();

            // Inclure toute la journée de fin
            LocalDateTime end = endDate.plusDays(1).atStartOfDay();

            requests = creditRequestRepository.findBySubmissionDateBetween(
                    start,
                    end.minusNanos(1)
            );
        }

        // Compter les demandes selon leur statut
        long pendingRequests = requests.stream()
                .filter(r -> r.getStatus() == CreditStatus.EN_ATTENTE)
                .count();

        long acceptedRequests = requests.stream()
                .filter(r -> r.getStatus() == CreditStatus.ACCEPTEE)
                .count();

        long refusedRequests = requests.stream()
                .filter(r -> r.getStatus() == CreditStatus.REFUSEE)
                .count();



        System.out.println("\n========== DEBUG DASHBOARD ==========");

        System.out.println("Nombre total de demandes : " + requests.size());

        for (CreditRequest r : requests) {

            System.out.println("\nRéférence : " + r.getReference());
            System.out.println("Statut : " + r.getStatus());
            System.out.println("Date dépôt : " + r.getSubmissionDate());
            System.out.println("Date décision : " + r.getDecisionDate());

            if (r.getSubmissionDate() != null &&
                    r.getDecisionDate() != null) {

                java.time.Duration duration =
                        java.time.Duration.between(
                                r.getSubmissionDate(),
                                r.getDecisionDate()
                        );

                System.out.println("Durée en secondes : " + duration.getSeconds());
                System.out.println("Durée en minutes : " + duration.toMinutes());
                System.out.println("Durée en heures : " + duration.toHours());
                System.out.println("Durée en jours : " + duration.toMinutes() / 1440.0);

            } else {
                System.out.println("ERREUR : Une des deux dates est NULL !");
            }
        }

        System.out.println("\n========== FIN DEBUG ==========\n");
        // Calculer le délai moyen uniquement pour les demandes traitées
        double averageDecisionTimeDays = requests.stream()

                .filter(r ->
                        (r.getStatus() == CreditStatus.ACCEPTEE ||
                                r.getStatus() == CreditStatus.REFUSEE)
                                && r.getSubmissionDate() != null
                                && r.getDecisionDate() != null
                )

                .mapToLong(r ->
                        java.time.Duration.between(
                                r.getSubmissionDate(),
                                r.getDecisionDate()
                        ).getSeconds()
                )

                .average()

                .orElse(0.0) / 86400.0;
        System.out.println("Délai moyen en jours avant arrondi : "
                + averageDecisionTimeDays);

        System.out.println("Délai moyen en jours après arrondi : "
                + Math.round(averageDecisionTimeDays * 100.0) / 100.0);

        // Retourner les statistiques
        Map<String, Object> statistics = new HashMap<>();

        statistics.put("pendingRequests", pendingRequests);
        statistics.put("acceptedRequests", acceptedRequests);
        statistics.put("refusedRequests", refusedRequests);

        statistics.put(
                "averageDecisionTimeDays",
                Math.round(averageDecisionTimeDays * 100.0) / 100.0
        );

        return statistics;
    }


    //telegram
    public CreditRequest createTelegramCreditRequest(
            BigDecimal amount,
            Integer duration,
            String telegramUserId) {

        TelegramAccount account =
                telegramAccountRepository
                        .findByTelegramUserId(telegramUserId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Compte Telegram non associé"
                                )
                        );

        String clientId = account.getClientId();

        return createCreditRequest(
                amount,
                duration,
                clientId,
                CreditChannel.TELEGRAM
        );
    }
}
