import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        PaymentEvent event1 = new PaymentEvent(
                "EVT-101",
                "ORD-501",
                new BigDecimal("2500.00"),
                PaymentStatus.SUCCESS);

        PaymentEvent event2 = new PaymentEvent(
                "EVT-101",
                "ORD-501",
                new BigDecimal("2500.00"),
                PaymentStatus.SUCCESS);

        PaymentEvent event3 = new PaymentEvent(
                "EVT-102",
                "ORD-501",
                new BigDecimal("2500.00"),
                PaymentStatus.SUCCESS);

        PaymentEventProcessor eventProcessor = new PaymentEventProcessor();

        eventProcessor.processEvent(event1);
        eventProcessor.processEvent(event2);
        eventProcessor.processEvent(event3);
    }
}
