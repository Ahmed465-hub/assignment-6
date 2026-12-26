public class OrderItem {
  Product product;
    int quantity;

    public OrderItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (quantity < 1 || quantity > 50) {
            throw new IllegalArgumentException("Quantity must be between 1 and 50");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotal(){
        return product.calculateItemTotal(product, quantity);
    }

    public void increaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Increase amount must be greater than zero");
        }
        if (quantity + amount > 50) {
            throw new IllegalArgumentException("Total quantity cannot exceed 50");
        }
        quantity += amount;
    }
    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
