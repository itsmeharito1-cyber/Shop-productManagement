
import java.util.*;

class OrderService {

    private Inventory inventory;
    private List<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    // Constructor
    public OrderService(Inventory inventory) {
        this.inventory = inventory;
    }

    // Place Order
    public void placeOrder(List<OrderItem> items) {

        if (items == null || items.isEmpty()) {
            System.out.println("Order cannot be empty");
            return;
        }

        // Combine duplicate product IDs
        HashMap<Integer, Integer> totalQuantity = new HashMap<>();

        for (OrderItem item : items) {

            totalQuantity.put(
                item.getproductid(),
                totalQuantity.getOrDefault(item.getproductid(), 0)
                    + item.getquantity()
            );
        }

        // Validate products and stock
        for (Map.Entry<Integer, Integer> entry : totalQuantity.entrySet()) {

            Product p = inventory.foundById(entry.getKey());

            if (p == null) {
                System.out.println("Product not found: " + entry.getKey());
                return;
            }

            if (entry.getValue() <= 0) {
                System.out.println("Invalid quantity");
                return;
            }

            if (p.getstock() < entry.getValue()) {
                System.out.println("Insufficient stock for: " + p.getname());
                return;
            }
        }

        // Reduce stock
        for (Map.Entry<Integer, Integer> entry : totalQuantity.entrySet()) {

            Product p = inventory.foundById(entry.getKey());

            p.decreaseStock(entry.getValue());
        }

        // Create Order
        Order order = new Order(nextOrderId);

        for (OrderItem item : items) {
            order.addItem(item);
        }

        orders.add(order);

        System.out.println("Order placed successfully!");
        System.out.println("Order ID: " + nextOrderId);

        nextOrderId++;
    }

    // Display Order History
    public void diplayorder() {

        if (orders.isEmpty()) {
            System.out.println("No orders available");
            return;
        }

        for (Order item : orders) {

            System.out.println("\nOrder ID: " + item.getorderId());
            System.out.println("Status: " + item.getStatus());

            for (OrderItem product : item.getItems()) {

                System.out.println(
                    "Product ID: " + product.getproductid()
                );

                System.out.println(
                    "Quantity: " + product.getquantity()
                );

                System.out.println(
                    "Price at Purchase: " + product.getpriceAtpurchase()
                );
            }
        }
    }

    // Cancel Order
    public void OrderCancell(int orderId) {

        for (Order item : orders) {

            if (item.getorderId() == orderId) {

                if (item.getStatus() == Order.Status.PENDING) {

                    for (OrderItem product : item.getItems()) {

                        Product p = inventory.foundById(
                            product.getproductid()
                        );

                        if (p != null) {
                            p.increaseStock(product.getquantity());
                        }
                    }

                    item.setStatus(Order.Status.CANCELLED);

                    System.out.println("Order cancelled successfully!");
                }
                else {
                    System.out.println("Order cannot be cancelled");
                }

                return;
            }
        }

        System.out.println("Order ID not found");
    }

    // Complete Order
    public void completeOrder(int orderId) {

        for (Order item : orders) {

            if (item.getorderId() == orderId) {

                if (item.getStatus() == Order.Status.PENDING) {

                    item.setStatus(Order.Status.COMPLETED);

                    System.out.println("Order completed successfully!");
                }
                else {
                    System.out.println(
                        "Order cannot be completed. Current status: "
                        + item.getStatus()
                    );
                }

                return;
            }
        }

        System.out.println("Order ID not found");
    }public List<Order> getOrders() {
    return orders;
}

public void addLoadedOrder(Order order) {
    orders.add(order);

    if (order.getorderId() >= nextOrderId) {
        nextOrderId = order.getorderId() + 1;
    }
}
}

