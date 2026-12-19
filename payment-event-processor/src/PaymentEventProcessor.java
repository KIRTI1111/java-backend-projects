public class PaymentEventProcessor {

    private final ProcessedEventRepository repository;
    private final PaymentEventValidator validator = new PaymentEventValidator();

    public PaymentEventProcessor(ProcessedEventRepository repository){
        this.repository = repository;
    }

    public void processEvent(PaymentEvent event) {

        System.out.println("Thread: " + Thread.currentThread().getName());

        validator.validate(event);

        boolean isNewEvent = repository.registerIfNew(event.eventId());

        if(!isNewEvent){
            System.out.println("Duplicate event: " + event.eventId());
            return;
        }

        System.out.println("Processing event: " + event.eventId());
        handlePaymentStatus(event);
    }

    private void handlePaymentStatus(PaymentEvent event) {

        switch (event.status()) {
            case SUCCESS ->
                System.out.println("Payment confirmed for order: "
                        + event.orderId());

            case FAILED ->
                System.out.println("Payment failed for order: "
                        + event.orderId());

            case PENDING ->
                System.out.println("Awaiting payment for order: "
                        + event.orderId());
        }
    }

}
