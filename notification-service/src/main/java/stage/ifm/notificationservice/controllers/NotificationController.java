package stage.ifm.notificationservice.controllers;


import org.springframework.security.access.prepost.PreAuthorize;
import stage.ifm.notificationservice.dto.NotificationResponse;
import stage.ifm.notificationservice.restclients.CustomerRestClient;
import stage.ifm.notificationservice.services.NotificationService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class NotificationController {

    private final NotificationService notificationService;
    private final CustomerRestClient customerRestClient;


    @PreAuthorize("hasAuthority('CLIENT')")
    @GetMapping("/myNotification")
    public ResponseEntity<List<NotificationResponse>> getMyNotifications(

    ) {
        String customerId = customerRestClient.me().id().toString();
        return ResponseEntity.ok(
                notificationService.getMyNotifications(customerId)
        );
    }


    @PreAuthorize("hasAuthority('CLIENT')")
    @GetMapping("/unread-count")
    public ResponseEntity<Map<String, Long>> getUnreadCount(

    ) {
        String customerId = customerRestClient.me().id().toString();
        return ResponseEntity.ok(
                Map.of(
                        "unreadCount",
                        notificationService.getUnreadCount(customerId)
                )
        );
    }


    @PreAuthorize("hasAuthority('CLIENT')")
    @PatchMapping("/{id}/read")
    public ResponseEntity<NotificationResponse> markAsRead(
            @PathVariable Long id

    ) {
        String customerId = customerRestClient.me().id().toString();
        return ResponseEntity.ok(
                notificationService.markAsRead(id, customerId)
        );
    }

    @PreAuthorize("hasAuthority('CLIENT')")
    @PatchMapping("/read-all")
    public ResponseEntity<Map<String, Integer>> markAllAsRead(

    ) {
        String customerId = customerRestClient.me().id().toString();
        int count = notificationService.markAllAsRead(customerId);

        return ResponseEntity.ok(
                Map.of("updatedCount", count)
        );
    }
}
