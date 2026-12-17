import java.math.BigDecimal;
import java.util.Objects;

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

    @Override
    public int hashCode() {
        return Objects.hash(eventId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        PaymentEvent other = (PaymentEvent) obj;

        return Objects.equals(eventId, other.eventId);
    }

}