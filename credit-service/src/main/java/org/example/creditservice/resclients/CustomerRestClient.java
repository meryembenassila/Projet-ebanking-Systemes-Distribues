package org.example.creditservice.resclients;


import org.example.creditservice.model.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {

    @GetMapping("/customers/{id}")
    Client getClientById(@PathVariable("id") String id);
    @GetMapping("/customers/me")
    Client me();
}
