
package org.example.creditservice.web;

import lombok.AllArgsConstructor;
import org.example.creditservice.entités.CreditRequest;
import org.example.creditservice.enums.CreditChannel;
import org.example.creditservice.enums.CreditStatus;
import org.example.creditservice.service.CreditRequestService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/credits")
@AllArgsConstructor
@CrossOrigin("*")
public class CreditRequestRestController {

    private CreditRequestService creditRequestService;

    @PreAuthorize("hasAuthority('CLIENT')")
    // Déposer une demande de crédit
    @PostMapping
    public CreditRequest createCreditRequest(
            @RequestParam BigDecimal amount,
            @RequestParam Integer duration,
            @RequestParam String clientId,
            @RequestParam CreditChannel channel) {

        return creditRequestService.createCreditRequest(
                amount, duration, clientId, channel);
    }

    // Récupérer toutes les demandes
    @GetMapping
    public List<CreditRequest> getAllCreditRequests() {
        return creditRequestService.getAllCreditRequests();
    }


    @PreAuthorize("hasAuthority('CLIENT')")
    // Récupérer les demandes d'un client
    @GetMapping("/client/{clientId}")
    public List<CreditRequest> getCreditRequestsByClientId(
            @PathVariable String clientId) {

        return creditRequestService.getCreditRequestsByClientId(clientId);
    }

    // Récupérer une demande par sa référence
    @GetMapping("/{reference}")
    public CreditRequest getCreditRequestByReference(
            @PathVariable String reference) {

        return creditRequestService.getCreditRequestByReference(reference);
    }


    @PreAuthorize("hasAuthority('CONSEILLER')")
    // Accepter ou refuser une demande
    @PutMapping("/{reference}/decision")
    public CreditRequest makeDecision(
            @PathVariable String reference,
            @RequestParam CreditStatus status,
            @RequestParam String motif) {

        return creditRequestService.makeDecision(
                reference, status, motif);
    }


    @PreAuthorize("hasAuthority('CONSEILLER')")
    // Tableau de bord conseiller
    @GetMapping("/dashboard")
    public Map<String, Object> getDashboardStatistics(

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate) {

        return creditRequestService.getDashboardStatistics(
                startDate,
                endDate
        );
    }
}
