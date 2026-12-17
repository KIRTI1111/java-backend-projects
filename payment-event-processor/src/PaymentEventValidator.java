import java.math.BigDecimal;

public class PaymentEventValidator {

    public void validate(PaymentEvent event) {

        if (event == null) {
            throw new InvalidPaymentEventException("Payment event cannot be null");
        }
        if (event.getEventId() == null || event.getEventId().isBlank()) {
            throw new InvalidPaymentEventException("Event ID cannot be null or blank");
        }
        if (event.getOrderId() == null || event.getOrderId().isBlank()) {
            throw new InvalidPaymentEventException("Order ID cannot be null or blank");
        }
        if (event.getAmount() == null || event.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPaymentEventException("Amount must be greater than zero");
        }
        if (event.getStatus() == null) {
            throw new InvalidPaymentEventException("Payment status cannot be null");
        }
    }
}
