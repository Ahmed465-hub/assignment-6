public class FragileProduct extends Product {

    private double packagingFee = 30.00; 

    public FragileProduct(String id, String name, double basePrice, double packagingFee) {
        super(id, name, basePrice);
        if (packagingFee < 0) {
            throw new IllegalArgumentException("Packaging fee cannot be negative");
        }
        this.packagingFee = packagingFee;
    }

    @Override
    public double calculateItemTotal(Product product, int quantity) {
        validateQuantity(quantity);
        return (product.getBasePrice() + packagingFee) * quantity; 
    }

    @Override
    public String getPriceNote() {
        return String.format("+ $%.2f packaging fee per unit", packagingFee);
    }

}
