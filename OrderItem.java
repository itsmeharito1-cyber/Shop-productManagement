
class OrderItem {

    private int productid;
    private int quantity;
    private double priceAtpurchase;

    // Constructor
    public OrderItem(int productid, int quantity, double priceAtpurchase) {
        this.productid = productid;
        this.quantity = quantity;
        this.priceAtpurchase = priceAtpurchase;
    }

    // Get Product ID
    public int getproductid() {
        return productid;
    }

    // Get Quantity
    public int getquantity() {
        return quantity;
    }

    // Get Purchase Price
    public double getpriceAtpurchase() {
        return priceAtpurchase;
    }
}
