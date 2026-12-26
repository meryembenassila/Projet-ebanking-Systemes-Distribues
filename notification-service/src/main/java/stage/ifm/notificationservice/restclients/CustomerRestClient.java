package stage.ifm.notificationservice.restclients;

import com.fasterxml.jackson.annotation.JsonAlias;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {
    record Client(@JsonAlias("Id") Long id, String name, String email) {}

    @GetMapping("/customers/me")
    Client me();
}