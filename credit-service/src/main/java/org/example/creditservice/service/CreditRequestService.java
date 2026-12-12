package org.example.creditservice.service;


import lombok.AllArgsConstructor;
import org.example.creditservice.entités.CreditRequest;
import org.example.creditservice.enums.CreditChannel;
import org.example.creditservice.enums.CreditStatus;
import org.example.creditservice.model.Client;
import org.example.creditservice.repositories.CreditRequestRepository;
import org.example.creditservice.resclients.CustomerRestClient;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
@Transactional
public class CreditRequestService {

    private CreditRequestRepository creditRequestRepository;
    private CustomerRestClient customerRestClient;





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

        return creditRequestRepository.save(request);
    }
}
