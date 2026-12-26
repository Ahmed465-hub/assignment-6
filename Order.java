
import java.util.Arrays;

public class Order {

    private final String orderId;
    private String customerName;
    private OrderItem[] items;
    private OrderStatus status;
    private String paymentMethodName;
    private double paymentFee;
    private double amountPaid;

    public Order(String orderId, String customerName) {

        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID cannot be null or empty");
        }

        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be null or empty");
        }

        this.orderId = orderId.trim();
        this.customerName = customerName.trim();

        this.items = new OrderItem[0];
        this.status = OrderStatus.PENDING;
        this.paymentMethodName = "";
        this.paymentFee = 0;
        this.amountPaid = 0;
    }

    public OrderItem addItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (quantity < 1 || quantity > 50) {
            throw new IllegalArgumentException("Quantity must be between 1 and 50");
        }
        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Cannot add items to an order that is not pending");
        }

        for (OrderItem item : items) {
            if (item.getProduct().getId().equalsIgnoreCase(product.getId())) {
                item.increaseQuantity(quantity);
                return item;
            }
        }

        OrderItem newItem = new OrderItem(product, quantity);
        items = Arrays.copyOf(items, items.length + 1);
        items[items.length - 1] = newItem;
        return newItem;
    }

    public void removeItem(String productId) {
        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Cannot remove items from an order that is not pending");
        }
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        }
        String targetId = productId.trim();
        int indexToRemove = -1;
        for (int i = 0; i < items.length; i++) {
            if (items[i].getProduct().getId().equalsIgnoreCase(targetId)) {
                indexToRemove = i;
                break;
            }
        }
        if (indexToRemove == -1) {
            throw new IllegalArgumentException("Product with ID " + productId + " not found in the order");
        }
        OrderItem[] newItems = new OrderItem[items.length - 1];
        System.arraycopy(items, 0, newItems, 0, indexToRemove);
        System.arraycopy(items, indexToRemove + 1, newItems, indexToRemove, items.length - indexToRemove - 1);
        items = newItems;
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public boolean pay(PaymentMethod method) {
        if (method == null) {
            throw new IllegalArgumentException("Payment method cannot be null");
        }
        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Cannot pay for an order that is not pending");
        }
        if (items.length == 0) {
            throw new IllegalStateException("Cannot pay for an order with no items");
        }
        double orderTotal = calculateTotal();
        double fee = method.calculateFee(orderTotal);
        boolean paymentSuccessful = method.pay(orderTotal + fee);
        if (paymentSuccessful) {
            this.paymentMethodName = method.getName();
            this.paymentFee = fee;
            this.amountPaid = orderTotal + fee;
            this.status = OrderStatus.PAID;
            return true;
        } else {
            return false;
        }
    }

    public void ship() {
        checkStatusUpdate(OrderStatus.SHIPPED);
           
       
    }
    public void deliver() {
        checkStatusUpdate(OrderStatus.DELIVERED);
    }
   public double cancel() {

    if (status == OrderStatus.PENDING) {
        checkStatusUpdate(OrderStatus.CANCELLED);
        return 0.0;
    }

    if (status == OrderStatus.PAID) {
        checkStatusUpdate(OrderStatus.CANCELLED);
        return calculateTotal();
    }
    if (status == OrderStatus.SHIPPED || status == OrderStatus.DELIVERED) {
        throw new IllegalStateException("Cannot cancel an order that has been shipped or delivered");
    }
    throw new IllegalStateException("Order " + orderId + " is already cancelled");
}

    public boolean checkStatusUpdate(OrderStatus newStatus) {
        if (!status.canMoveTo(newStatus)) {
            throw new IllegalStateException("Cannot move order " + orderId + " from " + status + " to " + newStatus);
        }
        this.status = newStatus;
        return true;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public double getPaymentFee() {
        return paymentFee;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public OrderItem[] getItems() {
        return Arrays.copyOf(items, items.length);
    }
}
