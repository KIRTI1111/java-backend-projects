import java.util.HashSet;
import java.util.Set;

public class PaymentEventProcessor {

    private final Set<PaymentEvent> processedEvents = new HashSet<>();

    public void processEvent(PaymentEvent event) {
        boolean isNewEvent = processedEvents.add(event);

        if (!isNewEvent) {
            System.out.println("Duplicate event: " + event.getEventId());
            return;
        }

        System.out.println("Processing event: " + event.getEventId());
    }

}
