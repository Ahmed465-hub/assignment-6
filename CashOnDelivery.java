public class CashOnDelivery implements PaymentMethod {

    

    @Override
    public String getName() {
        return "Cash on Delivery";
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 25.00;
    }

    @Override
    public boolean pay(double orderTotal) {
        return orderTotal > 0 && orderTotal <= 5000;
    }

}
