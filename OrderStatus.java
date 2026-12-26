public enum OrderStatus {
PENDING,
PAID,
SHIPPED,
DELIVERED,
CANCELLED;



public String getLabel() {
    switch (this) {
        case PENDING:
            return "Pending,waiting for payment";
        case PAID:
            return "Paid,waiting for shipment";
        case SHIPPED:
            return "Shipped,waiting for delivery";
        case DELIVERED:
            return "Delivered,waiting for confirmation";
        case CANCELLED:
            return "Cancelled,waiting for refund";
        default:
            throw new IllegalArgumentException("Unknown status: " + this);
    }
}

public boolean canMoveTo(OrderStatus next){
    switch (this) {
        case PENDING:
            return next == PAID || next == CANCELLED;
        case PAID:
            return next == SHIPPED || next == CANCELLED;
        case SHIPPED:
            return next == DELIVERED;
        case DELIVERED:
            return false;
        case CANCELLED:
            return false;
        default:
            throw new IllegalArgumentException("Unknown status: " + this);
    }
}

}