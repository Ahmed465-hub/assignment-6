public class BulkProduct extends Product {

    private final int bulkThreshold=2;

    private double discountPercent;

    public BulkProduct(String id, String name, double basePrice, double discountPercent) {
        super(id, name, basePrice);

        if (discountPercent < 0 || discountPercent > 50) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 50");
        }
       
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateItemTotal(Product product, int quantity) {
        validateQuantity(quantity);
        if (quantity < bulkThreshold) {
            return product.getBasePrice() * quantity;
        }
        else {
            double discountedPrice = product.getBasePrice() * (1 - discountPercent / 100);
            return discountedPrice * quantity;
        }
}

    @Override
    public String getPriceNote() {
        return "Bulk discount of " + discountPercent + "% for orders of " + bulkThreshold + " or more.";
    }
}
