import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        PaymentEvent event1 = new PaymentEvent("EVT-101",
                "ORD-501",
                new BigDecimal("2500.00"),
                PaymentStatus.SUCCESS);

        System.out.println(event1);
    }
}
