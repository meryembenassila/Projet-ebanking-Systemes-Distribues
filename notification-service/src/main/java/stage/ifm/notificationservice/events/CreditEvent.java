package stage.ifm.notificationservice.events;


import java.math.BigDecimal;
import java.time.Instant;

public record CreditEvent(
        String eventId,
        String eventType,
        String reference,
        String customerId,
        BigDecimal amount,
        Integer durationMonths,
        String status,
        String reason,
        String channel,
        Instant occurredAt
) {
}
