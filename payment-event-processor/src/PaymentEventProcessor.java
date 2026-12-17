import java.util.HashSet;
import java.util.Set;

public class PaymentEventProcessor {

    private final Set<PaymentEvent> processedEvents = new HashSet<>();
    private final PaymentEventValidator validator = new PaymentEventValidator();

    public void processEvent(PaymentEvent event) {
        validator.validate(event);
        boolean isNewEvent = processedEvents.add(event);

        if (!isNewEvent) {
            System.out.println("Duplicate event: " + event.getEventId());
            return;
        }

        System.out.println("Processing event: " + event.getEventId());
        handlePaymentStatus(event);
    }

    private void handlePaymentStatus(PaymentEvent event) {

        switch (event.getStatus()) {
            case SUCCESS ->
                System.out.println("Payment confirmed for order: "
                        + event.getOrderId());

            case FAILED ->
                System.out.println("Payment failed for order: "
                        + event.getOrderId());

            case PENDING ->
                System.out.println("Awaiting payment for order: "
                        + event.getOrderId());
        }
    }

}
