import java.util.Scanner;


public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        Store store = new Store();

        while (true) {

            showMenu();

            try {
                int choice = readInt("Choose an option: ");

                switch (choice) {

                    case 1:
                        viewProducts(store);
                        break;

                    case 2:
                        createOrder(store);
                        break;

                    case 3:
                        addProduct(store);
                        break;

                    case 4:
                        removeProduct(store);
                        break;

                    case 5:
                        viewOrder(store);
                        break;

                    case 6:
                        payForOrder(store);
                        break;

                    case 7:
                        shipOrder(store);
                        break;

                    case 8:
                        deliverOrder(store);
                        break;

                    case 9:
                        cancelOrder(store);
                        break;

                    case 10:
                        viewAllOrders(store);
                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        return;

                    default:
                        System.out.println("Error: Invalid option. Please choose a number from the menu.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");

           

            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static void showMenu() {

        System.out.println("\n===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
    }

    public static int readInt(String message) {
        System.out.print(message);
        return Integer.parseInt(input.nextLine().trim());
    }

    public static double readDouble(String message) {
        System.out.print(message);
        return Double.parseDouble(input.nextLine().trim());
    }

    public static void viewProducts(Store store) {

        Product[] products = store.getCatalog();

        System.out.println("\n--- Product Catalog ---");
        System.out.println("ID | Name | Price | Pricing");

        for (Product product : products) {
            System.out.println(
                    product.getId() + " | " +
                            product.getName() + " | " +
                            String.format("%.2f", product.getBasePrice()) + " | " +
                            product.getPriceNote());
        }
    }

    // 2. Create new order
    public static void createOrder(Store store) {

        System.out.print("Customer name: ");
        String customerName = input.nextLine();

        Order order = store.createOrder(customerName);

        System.out.println("Order " + order.getOrderId()
                + " created for " + order.getCustomerName()
                + ". Status: " + order.getStatus());
    }

    
    public static void addProduct(Store store) {

        System.out.print("Order ID: ");
        String orderId = input.nextLine();

        Order order = store.findOrder(orderId);
        System.out.print("Product ID: ");
        String productId = input.nextLine();

        Product product = store.findProduct(productId);

        int quantity = readInt("Quantity: ");

        OrderItem item = order.addItem(product, quantity);

        System.out.println("Added " + quantity + " x "
                + product.getName() + " to " + order.getOrderId()
                + ". Now: quantity " + item.getQuantity()
                + ", line total " + String.format("%.2f", item.getTotal()));
    }

    // 4. Remove product from order
    public static void removeProduct(Store store) {

        System.out.print("Order ID: ");
        String orderId = input.nextLine();

        Order order = store.findOrder(orderId);

        System.out.print("Product ID: ");
        String productId = input.nextLine();

        order.removeItem(productId);

        System.out.println("Removed " + productId + " from "
                + order.getOrderId() + ". New total: "
                + String.format("%.2f", order.calculateTotal()));
    }

    // 5. View order details
    public static void viewOrder(Store store) {

        System.out.print("Order ID: ");
        String orderId = input.nextLine();

        Order order = store.findOrder(orderId);

        System.out.println("\n----------------------------------------------");
        System.out.println("Order: " + order.getOrderId()
                + "        Customer: " + order.getCustomerName());

        System.out.println("Status: " + order.getStatus()
                + " (" + order.getStatus().getLabel() + ")");

        System.out.println("----------------------------------------------");

        OrderItem[] items = order.getItems();

        if (items.length == 0) {
            System.out.println("(no items yet)");
        } else {

            System.out.println("# | Product | Qty | Line Total");
            System.out.println("--------------------------------");

            for (int i = 0; i < items.length; i++) {

                OrderItem item = items[i];

                System.out.println(
                        (i + 1) + " | " +
                                item.getProduct().getName() + " | " +
                                item.getQuantity() + " | " +
                                String.format("%.2f", item.getTotal()));
            }
        }

        System.out.println("----------------------------------------------");
        System.out.println("Order Total: "
                + String.format("%.2f", order.calculateTotal()));

        if (order.getStatus() != OrderStatus.PENDING
                && order.getPaymentMethodName() != null
                && !order.getPaymentMethodName().isEmpty()) {

            System.out.println("Paid with: " + order.getPaymentMethodName());

            System.out.println("Fee: "
                    + String.format("%.2f", order.getPaymentFee())
                    + " | Amount charged: "
                    + String.format("%.2f", order.getAmountPaid()));
        }
    }

    // 6. Pay for order
    public static void payForOrder(Store store) {

        System.out.print("Order ID: ");
        String orderId = input.nextLine();

        Order order = store.findOrder(orderId);

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException("Cannot pay for an order that is not pending");
        }
        if (order.getItems().length == 0) {
            throw new IllegalStateException("Cannot pay for an order with no items");
        }

        System.out.println("Order total: "
                + String.format("%.2f", order.calculateTotal()));

        System.out.println("Payment method:");
        System.out.println("1. Cash on Delivery");
        System.out.println("2. Card");
        System.out.println("3. Wallet");

        int choice = readInt("Choose method: ");

        PaymentMethod method;

        switch (choice) {

            case 1:
                method = new CashOnDelivery();
                break;

            case 2:
                System.out.print("Card holder name: ");
                String holderName = input.nextLine();

                System.out.print("Card number: ");
                String cardNumber = input.nextLine();

                double limit = readDouble("Available limit: ");

                method = new CardPayment(holderName, cardNumber, limit);
                break;

            case 3:
                System.out.print("Phone number: ");
                String phone = input.nextLine();

                double balance = readDouble("Wallet balance: ");

                method = new WalletPayment(phone, balance);
                break;

            default:
                throw new IllegalArgumentException("Invalid payment method choice");
        }

        boolean success = order.pay(method);

        if (success) {

            System.out.println("Payment successful with " + method.getName() + ".");

            System.out.println("Order total: "
                    + String.format("%.2f", order.calculateTotal())
                    + " | Fee: "
                    + String.format("%.2f", order.getPaymentFee())
                    + " | Amount charged: "
                    + String.format("%.2f", order.getAmountPaid()));

            System.out.println("Order " + order.getOrderId()
                    + " is now " + order.getStatus() + ".");

        } else {

            System.out.println("Payment declined by " + method.getName()
                    + ". Order " + order.getOrderId()
                    + " is still PENDING.");
        }
    }

    // 7. Ship order
    public static void shipOrder(Store store) {

        System.out.print("Order ID: ");
        String orderId = input.nextLine();

        Order order = store.findOrder(orderId);

        order.ship();

        System.out.println("Order " + order.getOrderId()
                + " is now " + order.getStatus() + ".");
    }

    // 8. Deliver order
    public static void deliverOrder(Store store) {

        System.out.print("Order ID: ");
        String orderId = input.nextLine();

        Order order = store.findOrder(orderId);

        order.deliver();

        System.out.println("Order " + order.getOrderId()
                + " is now " + order.getStatus() + ".");
    }

    // 9. Cancel order
    public static void cancelOrder(Store store) {

        System.out.print("Order ID: ");
        String orderId = input.nextLine();

        Order order = store.findOrder(orderId);

        double refund = order.cancel();

        if (refund > 0) {

            System.out.println("Order " + order.getOrderId()
                    + " has been cancelled.");

            System.out.println("Refund amount: "
                    + String.format("%.2f", refund));

            System.out.println("Payment fee is not refunded: "
                    + String.format("%.2f", order.getPaymentFee()));

        } else {

            System.out.println("Order " + order.getOrderId()
                    + " has been cancelled. No refund is needed.");
        }
    }

    public static void viewAllOrders(Store store) {

        Order[] orders = store.getAllOrders();

        if (orders.length == 0) {
            System.out.println("No orders yet.");
            return;
        }

        System.out.println("\n--- All Orders ---");

        System.out.println("Order ID | Customer | Lines | Total | Status");
        System.out.println("---------------------------------------------");
        for (Order order : orders) {
            System.out.println(
                    order.getOrderId() + " | " +
                            order.getCustomerName() + " | " +
                            order.getItems().length + " | " +
                            String.format("%.2f", order.calculateTotal()) + " | " +
                            order.getStatus());
        }
    }
}
