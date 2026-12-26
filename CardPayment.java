public class CardPayment implements PaymentMethod {

    String cardHolderName;
    String cardNumber;
    double availableLimit;

    public CardPayment(String cardHolderName, String cardNumber, double availableLimit) {
        if (cardHolderName == null || cardHolderName.isBlank()) {
            throw new IllegalArgumentException("Card holder name cannot be null or empty.");
        }
        if (cardNumber == null || cardNumber.length() != 16 || !cardNumber.matches("\\d+")) {
            throw new IllegalArgumentException("Card number must be exactly 16 digits.");
        }
        if (availableLimit < 0) {
            throw new IllegalArgumentException("Available limit cannot be negative.");
        }
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.availableLimit = availableLimit;
    }

    @Override
    public String getName() {
        return "the card end with " + cardNumber.substring(cardNumber.length() - 4);
    }

    @Override
    public double calculateFee(double orderTotal) {
        return orderTotal * 0.02; 
    }

    @Override
    public boolean pay(double orderTotal) {
        if (orderTotal <= 0) {
            return false;
        }
        if (orderTotal > availableLimit) {
            System.out.println("Payment failed: Insufficient available limit.");
            return false;
        }
        availableLimit -= orderTotal;
        System.out.println("Processing card payment of " + String.format("%.2f", orderTotal));
        return true;
    }

}
