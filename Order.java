
import java.util.*;

class Order {

    enum Status {
        PENDING,
        COMPLETED,
        CANCELLED
    }

    private int orderId;
    private Status status;
    private List<OrderItem> items = new ArrayList<>();

    // Constructor
    public Order(int orderId) {
        this.orderId = orderId;
        this.status = Status.PENDING;
    }

    // Get Order ID
    public int getorderId() {
        return orderId;
    }

    // Get Order Status
    public Status getStatus() {
        return status;
    }

    // Update Order Status
    public void setStatus(Status status) {
        this.status = status;
    }

    // Add Item to Order
    public void addItem(OrderItem item) {
        items.add(item);
    }

    // Get Order Items
    public List<OrderItem> getItems() {
        return items;
    }
}
