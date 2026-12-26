public class RegularProduct extends Product {

    public RegularProduct(String id, String name, double basePrice) {
        super(id, name, basePrice);
    }

    @Override
    public double calculateItemTotal(Product product, int quantity) {
        validateQuantity(quantity);
        return product.getBasePrice() * quantity;
    }

    @Override
    public String getPriceNote() {
        return "Standard price.";
    }

}
