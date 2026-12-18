import java.math.BigDecimal;
import java.util.List;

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

                PaymentEvent event4 = new PaymentEvent(
                                "EVT-103",
                                "ORD-502",
                                new BigDecimal("-500.00"),
                                PaymentStatus.SUCCESS);

                PaymentEvent event5 = new PaymentEvent(
                                "EVT-104",
                                "ORD-503",
                                new BigDecimal("1200.00"),
                                PaymentStatus.FAILED);

                PaymentEvent event6 = new PaymentEvent(
                                "EVT-105",
                                "ORD-504",
                                new BigDecimal("800.00"),
                                PaymentStatus.PENDING);

                ProcessedEventRepository repository = new InMemoryProcessedEventRepository();

                PaymentEventProcessor eventProcessor = new PaymentEventProcessor(repository);

                List<PaymentEvent> events = List.of(event1, event2, event3, event4, event5, event6);

                for (PaymentEvent event : events) {
                        try {
                                eventProcessor.processEvent(event);
                        } catch (InvalidPaymentEventException e) {
                                System.out.println("Rejected event: " + e.getMessage());
                        }
                }

                System.out.println("Finished handling all events");
        }
}
