public class WalletPayment implements PaymentMethod {
    String phoneNumber;
    private double Balance;

    public WalletPayment(String phoneNumber, double Balance) {
       if (Balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        if (phoneNumber == null || phoneNumber.length() != 11 || !phoneNumber.matches("\\d+") || !phoneNumber.startsWith("01")) {
            throw new IllegalArgumentException("Phone number must be 11 digits starting with 01");
        }
        this.phoneNumber = phoneNumber;
        this.Balance = Balance;
    }
    @Override
    public String getName() {
        return "the wallet " + phoneNumber;
    }
    @Override
    public double calculateFee(double orderTotal) {
        return 0.00;
    }
    @Override
    public boolean pay(double orderTotal) {
        if (orderTotal > 0 && Balance >= orderTotal) {
            Balance -= orderTotal;
            return true;
        } else {
            return false;
        }
    }
}
