class Product
{
   private int id;
   private String name;
   private double price;
   private  int stockQuantity;
     Product(int id,String name,double price,int stockQuantity)
     { 
        this.id=id;
        this.name=name;
       this.price=price;
       this.stockQuantity=stockQuantity;
     }
     public void updatePrice(double newPrice)
{
    if(newPrice <= 0)
    {
        System.out.println("Invalid price");
        return;
    }

    price = newPrice;
    System.out.println("Price updated successfully");
}public void updateStock(int newStock)
{
    if(newStock < 0)
    {
        System.out.println("Invalid stock quantity");
        return;
    }

    stockQuantity = newStock;
    System.out.println("Stock updated successfully");
}
     public int getid()
     {
        return id;
     }
     public int getstock(){
     return stockQuantity;}
     public double getprice()
     {
        return price;
     }
     public String getname()
     {
        return name;
     }

   public void increaseStock(int amount)
{
    if(amount <= 0)
    {
        System.out.println("Invalid amount");
        return;
    }

    stockQuantity = stockQuantity + amount;
    System.out.println("Stock increased successfully");
}

public void decreaseStock(int amount)
{
    if(amount <= 0)
    {
        System.out.println("Invalid amount");
    }
    else if(amount > stockQuantity)
    {
        System.out.println("Insufficient stock");
    }
    else
    {
        stockQuantity = stockQuantity - amount;
        System.out.println("Stock decreased successfully");
    }
}
}