package movietickets;

public class CardPaymentProcessor extends AbstractPaymentProcessor {

    @Override
    public boolean processPayment(String bank, String card, String pin) throws BookingException {
        validateCard(card, pin); // Reuse shared validation logic
        System.out.println("Payment Successful via " + bank);
        return true;
    }
}
