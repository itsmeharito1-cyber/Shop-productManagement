
import java.io.*;
import java.util.LinkedHashMap;
import java.util.Map;

class FileStorage {

    // Save Products
    public void saveProducts(Inventory inventory) {

        try {

            BufferedWriter bw = new BufferedWriter(
                new FileWriter("data/products.txt")
            );

            for (Product p : inventory.ls) {

                bw.write(
                    p.getid() + "," +
                    p.getname() + "," +
                    p.getprice() + "," +
                    p.getstock()
                );

                bw.newLine();
            }

            bw.close();

            System.out.println("Products saved successfully");

        }
        catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    // Load Products
    public void loadProducts(Inventory inventory) {

        try {

            BufferedReader br = new BufferedReader(
                new FileReader("data/products.txt")
            );

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double price = Double.parseDouble(data[2]);
                int stock = Integer.parseInt(data[3]);

                Product p = new Product(id, name, price, stock);

                inventory.addProduct(p);
            }

            br.close();

            System.out.println("Products loaded successfully");

        }
        catch (FileNotFoundException e) {
            System.out.println("No previous product file found.");
        }
        catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
        catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid product data in file.");
        }
    }
    public void saveOrders(OrderService os) {

    try {

        BufferedWriter bw = new BufferedWriter(
            new FileWriter("data/orders.txt")
        );

        for (Order order : os.getOrders()) {

            for (OrderItem item : order.getItems()) {

                bw.write(
                    order.getorderId() + "," +
                    order.getStatus() + "," +
                    item.getproductid() + "," +
                    item.getquantity() + "," +
                    item.getpriceAtpurchase()
                );

                bw.newLine();
            }
        }

        bw.close();

        System.out.println("Orders saved successfully");

    }
    catch (IOException e) {
        System.out.println("File error: " + e.getMessage());
    }
}

public void loadOrders(OrderService os) {

    try {

        BufferedReader br = new BufferedReader(
            new FileReader("data/orders.txt")
        );

        // Store orders temporarily using order ID
        Map<Integer, Order> loadedOrders = new LinkedHashMap<>();

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            int orderId = Integer.parseInt(data[0]);
            Order.Status status = Order.Status.valueOf(data[1]);
            int productId = Integer.parseInt(data[2]);
            int quantity = Integer.parseInt(data[3]);
            double price = Double.parseDouble(data[4]);

            // Check whether this order already exists
            Order order = loadedOrders.get(orderId);

            if (order == null) {

                order = new Order(orderId);
                order.setStatus(status);

                loadedOrders.put(orderId, order);
            }

            // Add product details to the existing order
            OrderItem item = new OrderItem(
                productId, quantity, price
            );

            order.addItem(item);
        }

        br.close();

        // Add restored orders to OrderService
        for (Order order : loadedOrders.values()) {
            os.addLoadedOrder(order);
        }

        System.out.println("Orders loaded successfully");

    }
    catch (FileNotFoundException e) {
        System.out.println("No previous order history found");
    }
    catch (IOException e) {
        System.out.println("Error loading orders: " + e.getMessage());
    }
}

}
