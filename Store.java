
import java.util.Arrays;

public class Store {

    private Product[] catalog;
    private Order[] orders;
    private int nextOrderNumber;

    public Store() {

        catalog = new Product[6];

        catalog[0] = new RegularProduct("P1", "Wireless Mouse", 250);

        catalog[1] = new BulkProduct("P2", "USB-C Cable", 120, 10);

        catalog[2] = new FragileProduct("P3", "Glass Vase", 480, 30);

        catalog[3] = new BulkProduct("P4", "Notebook A5", 45, 15);

        catalog[4] = new RegularProduct("P5", "Desk Lamp", 900);

        catalog[5] = new FragileProduct("P6", "Ceramic Mug Set", 260, 20);

        orders = new Order[0];
        nextOrderNumber = 1001;
    }

    public Product[] getCatalog() {
        return Arrays.copyOf(catalog, catalog.length);
    }

    public Product findProduct(String productId) {

        if (productId == null) {
            throw new IllegalArgumentException("Product ID cannot be null");
        }

        for (Product product : catalog) {

            if (product.getId().equalsIgnoreCase(productId.trim())) {
                return product;
            }
        }

        throw new IllegalArgumentException("Product not found: " + productId);
    }

    public Order createOrder(String customerName) {

        String orderId = "ORD-" + nextOrderNumber;

        Order newOrder = new Order(orderId, customerName);

        orders = Arrays.copyOf(orders, orders.length + 1);
        orders[orders.length - 1] = newOrder;

        nextOrderNumber++;

        return newOrder;
    }

    public Order findOrder(String orderId) {

        if (orderId == null) {
            throw new IllegalArgumentException("Order ID cannot be null");
        }

        for (Order order : orders) {

            if (order.getOrderId().equalsIgnoreCase(orderId.trim())) {
                return order;
            }
        }

        throw new IllegalArgumentException("Order not found: " + orderId);
    }

    public Order[] getAllOrders() {
        return Arrays.copyOf(orders, orders.length);
    }
}
