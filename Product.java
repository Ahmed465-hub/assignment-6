public abstract class Product {

    String id;
    String name;
    double basePrice;

    public Product(String id, String name, double basePrice) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        if (basePrice < 0) {
            throw new IllegalArgumentException("Product base price cannot be negative");
        }
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getBasePrice() {
        return basePrice;
    }

    public abstract double calculateItemTotal(Product product, int quantity);
    public abstract String getPriceNote();
    protected void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }
}
