import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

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

                // Thread thread1 = new Thread(() -> {
                // eventProcessor.processEvent(event1);
                // });

                // Thread thread2 = new Thread(() -> {
                // eventProcessor.processEvent(event1);
                // });

                // thread1.start();
                // thread2.start();

                ExecutorService executor = Executors.newFixedThreadPool(3);

                List<PaymentEvent> events = List.of(event1, event2, event3, event4, event5, event6);

                // for (PaymentEvent event : events) {
                // try {
                // eventProcessor.processEvent(event);
                // } catch (InvalidPaymentEventException e) {
                // System.out.println("Rejected event: " + e.getMessage());
                // }
                // }

                // System.out.println("Finished handling all events");

                for (PaymentEvent event : events) {
                        executor.submit(() -> {
                                try {
                                        eventProcessor.processEvent(event);
                                } catch (InvalidPaymentEventException e) {
                                        System.out.println("Rejected event: " + e.getMessage());
                                }

                        });
                }
                executor.shutdown();
                try {
                        if (executor.awaitTermination(10, TimeUnit.SECONDS)) {
                                System.out.println("Finished handling all events");
                        } else {
                                System.out.println("Processing is still in progress");
                        }
                } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                }
        }
}
