import java.util.*;
class Inventory
{
    List<Product>ls=new ArrayList<>();
   public void addProduct(Product p)
{
    for(Product k : ls)
    {
        if(k.getid() == p.getid())
        {
            System.out.println("Duplicate ID is not allowed");
            return;
        }
    }

    ls.add(p);
    System.out.println("Product inserted successfully");
}
    public Product foundById(int id)
    {
        for(Product p:ls)
        {
            if(p.getid()==id)
            {
                return p;
            }
            
        }
        System.out.println("Product not found");
        return null;
       
    }public void removeProduct(int id)
{
    for(Product p : ls)
    {
        if(p.getid() == id)
        {
            ls.remove(p);
            System.out.println("Product removed successfully");
            return;
        }
    }

    System.out.println("Product ID not found");
}
public void listdisplay()
{
     if(ls.isEmpty())
    {
        System.out.println("No products available");
        return;
    }
    for(Product p:ls){
          String output=String.format("%.2f", p.getprice());
       System.out.println("Id:"+p.getid()+" "+"Name:"+p.getname()+" "+"Stockquantitiy:"+p.getstock());
       System.out.println("price:"+output);
      
    }
}
public void lowStockAlert(int threshold)
{
    for(Product product : ls)
    {
        if(product.getstock() < threshold)
        {
            System.out.println(product.getid()+" "+product.getname());
        }
    }
}

}

