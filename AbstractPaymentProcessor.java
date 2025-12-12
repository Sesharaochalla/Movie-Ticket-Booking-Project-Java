package movietickets;

public abstract class AbstractPaymentProcessor {
    public abstract boolean processPayment(String bank, String card, String pin) throws BookingException;

    // Optional shared logic
    protected void validateCard(String card, String pin) throws BookingException {
        if (card.length() < 12 || pin.length() < 4)
            throw new BookingException("Invalid Card or PIN!");
    }
}
