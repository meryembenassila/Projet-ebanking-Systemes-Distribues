
package org.example.creditservice.web;
import org.example.creditservice.repositories.CreditRequestRepository;
import org.example.creditservice.resclients.CustomerRestClient;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import lombok.AllArgsConstructor;
import org.example.creditservice.entités.CreditRequest;
import org.example.creditservice.enums.CreditChannel;
import org.example.creditservice.enums.CreditStatus;
import org.example.creditservice.service.CreditRequestService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/credits")
@AllArgsConstructor
public class CreditRequestRestController {
    private CreditRequestService creditRequestService;
    private CreditRequestRepository creditRequestRepository;
    private CustomerRestClient customerRestClient;

    private String currentClientId() {
        return customerRestClient.me().getId().toString();
    }

    @PreAuthorize("hasAuthority('CLIENT')")
    @PostMapping
    public CreditRequest create(@RequestParam BigDecimal amount,
                                @RequestParam Integer duration) {
        return creditRequestService.createCreditRequest(
                amount, duration, currentClientId(), CreditChannel.ANGULAR);
    }

    @PreAuthorize("hasAuthority('CLIENT')")
    @GetMapping("/me")
    public List<CreditRequest> myRequests() {
        return creditRequestRepository.findByClientId(currentClientId());
    }

    @PreAuthorize("hasAuthority('CONSEILLER')")
    @GetMapping
    public List<CreditRequest> all() {
        return creditRequestService.getAllCreditRequests();
    }

    @PreAuthorize("hasAnyAuthority('CLIENT','CONSEILLER')")
    @GetMapping("/{reference}")
    public CreditRequest byReference(@PathVariable String reference,
                                     Authentication auth) {
        CreditRequest request = creditRequestService.getCreditRequestByReference(reference);
        boolean conseiller = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("CONSEILLER"));
        if (!conseiller && !request.getClientId().equals(currentClientId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        return request;
    }

    @PreAuthorize("hasAuthority('CONSEILLER')")
    @PutMapping("/{reference}/decision")
    public CreditRequest decide(@PathVariable String reference,
                                @RequestParam CreditStatus status,
                                @RequestParam String motif) {
        return creditRequestService.makeDecision(reference, status, motif);
    }

    @PreAuthorize("hasAuthority('CONSEILLER')")
    @GetMapping("/dashboard")
    public Map<String, Object> dashboard(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return creditRequestService.getDashboardStatistics(startDate, endDate);
    }
}