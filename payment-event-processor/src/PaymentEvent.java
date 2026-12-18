import java.math.BigDecimal;

public record PaymentEvent(
        String eventId,
        String orderId,
        BigDecimal amount,
        PaymentStatus status) {

}
