import java.math.BigDecimal;

public class PaymentEventValidator {

    public void validate(PaymentEvent event) {

        if (event == null) {
            throw new InvalidPaymentEventException("Payment event cannot be null");
        }
        if (event.eventId() == null || event.eventId().isBlank()) {
            throw new InvalidPaymentEventException("Event ID cannot be null or blank");
        }
        if (event.orderId() == null || event.orderId().isBlank()) {
            throw new InvalidPaymentEventException("Order ID cannot be null or blank");
        }
        if (event.amount() == null || event.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPaymentEventException("Amount must be greater than zero");
        }
        if (event.status() == null) {
            throw new InvalidPaymentEventException("Payment status cannot be null");
        }
    }
}
