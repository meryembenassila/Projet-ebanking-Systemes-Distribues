package org.example.customer_service.web;


import lombok.AllArgsConstructor;
import org.example.customer_service.entities.Customer;
import org.example.customer_service.repositories.CustomerRepository;
import org.example.customer_service.service.CustomerService;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@AllArgsConstructor
public class CustomerController {

    private CustomerService customerService;
    private CustomerRepository customerRepository;

    @PreAuthorize("hasAuthority('CONSEILLER')")
    @GetMapping("/customers")
    public List<Customer> getAllCustomers(){
        return customerService.getAllCustomers() ;   }


    @PreAuthorize("hasAuthority('CONSEILLER')")
    @GetMapping("/customers/{id}")
    public Customer getAllCustomerByID(@PathVariable Long id ){
        return customerService.getAllCustomerByID(id);

    }

  @PostMapping("/customers")
    public Customer save(@RequestBody Customer customer){
        return customerService.save(customer);

    }


    @PreAuthorize("hasAuthority('CLIENT')")
    @GetMapping("/customers/me")
    public Customer me(@AuthenticationPrincipal Jwt jwt) {
        return customerRepository.findByKeycloakId(jwt.getSubject())
                .orElseGet(() -> {
                    // première connexion : on relie par l'email vérifié
                    if (!Boolean.TRUE.equals(jwt.getClaimAsBoolean("email_verified")))
                        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Email non vérifié");
                    Customer c = customerRepository
                            .findByEmailIgnoreCase(jwt.getClaimAsString("email"))
                            .filter(x -> x.getKeycloakId() == null)
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client inconnu"));
                    c.setKeycloakId(jwt.getSubject());
                    return customerRepository.save(c);
                });
    }
}
