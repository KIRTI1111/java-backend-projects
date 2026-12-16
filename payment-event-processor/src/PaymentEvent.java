import java.math.BigDecimal;

public final class PaymentEvent {

    private final String eventId;
    private final String orderId;
    private final BigDecimal amount;
    private final PaymentStatus status;

    public PaymentEvent(String eventId, String orderId, BigDecimal amount, PaymentStatus status) {
        this.eventId = eventId;
        this.orderId = orderId;
        this.amount = amount;
        this.status = status;
    }

    public String getEventId() {
        return eventId;
    }

    public String getOrderId() {
        return orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "PaymentEvent [eventId=" + eventId + ", orderId=" + orderId + ", amount=" + amount + ", status=" + status
                + "]";
    }

    

}