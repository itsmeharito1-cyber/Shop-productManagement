import java.util.*;
 public class Main_12
  {
    public static void main(String[]arg)
    { int ch,id,stockQuantity,amount,n;
        String name;
        double price;

        Scanner sc=new Scanner(System.in);
       Inventory in = new Inventory();
       do{
            System.out.println("====INVENTORY MANAGEMENT===");
            System.out.println("1.ADD PRODUCT\n"+"2.LIST PRODUCT\n"+"3.Increase Stock\n"+"4.Decrease Stock\n"+"5.Search\n"+"6.Lowstock\n"+"7. Remove Product\n"+"8.Update price\n"+"9.Update stock\n"+"10. Exit");
            System.out.println("enter your choice:");
            ch=sc.nextInt();
            switch (ch) {
                case 1:{
                   System.out.println("Enter the number of product to insert:");
                   n=sc.nextInt();
                   for(int i=0;i<n;i++){
                    System.out.println("enter the id:");
                    id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("enter the name:");
                    name=sc.nextLine();
                    System.out.println("enter the price:");
                    price=sc.nextDouble();
                    System.out.println("enter the stockquantity:");
                    stockQuantity=sc.nextInt();
                    if(price < 0 || stockQuantity < 0)
{
    System.out.println("Price and stockquantity must greater than zero");
            break;
}
                    Product pd=new Product(id, name, price, stockQuantity);
                    in.addProduct(pd);}
                    break;
                }
                case 2:
                    {
                        System.out.println("===THE PRODUCT LIST===");
                        in.listdisplay();
                        break;
                    }
                    case 3:
                        {
                            System.out.println("enter the id :");
                            id=sc.nextInt();
                            System.out.println("enter the amount to increase:");
                            amount=sc.nextInt();
                                Product p = in.foundById(id);

                                if(p != null)
                        {
                                 p.increaseStock(amount);
                            }
                            else
                {
                         System.out.println("Product not found");
                        }
                            break;
                        }
                    case 4:{
                          System.out.println("enter the id :");
                            id=sc.nextInt();
                            System.out.println("enter the amount to decrease:");
                            amount=sc.nextInt();
                                Product p = in.foundById(id);

                                if(p != null)
                        {
                                 p.decreaseStock(amount);
                            }
                            else
                {
                         System.out.println("Product not found");
                        }
                            break;

                    }
                    case 5:
                        {
                            System.out.println("Enter the id to found:");
                            id=sc.nextInt();
                           Product p = in.foundById(id);

if(p != null)
{
    System.out.println("ID: " + p.getid());
    System.out.println("Name: " + p.getname());
    System.out.println("Price: " + String.format("%.2f", p.getprice()));
    System.out.println("Stock: " + p.getstock());
}
break;
                        }

                        case 6:
                            {
                                System.out.println("Enter the mininumstock to find:");
                                n=sc.nextInt();
                              in.lowStockAlert(n);
                            break;
                        }
                        case 7:
                            {
                                   System.out.println("Enter product ID to remove:");
    id = sc.nextInt();

    in.removeProduct(id);
    break;
}                       case 8:
{
    System.out.println("Enter product ID:");
    id = sc.nextInt();

    Product p = in.foundById(id);

    if(p != null)
    {
        System.out.println("Enter new price:");
        price = sc.nextDouble();

        p.updatePrice(price);
    }

    break;
}case 9:
{
    System.out.println("Enter product ID:");
    id = sc.nextInt();

    Product p = in.foundById(id);

    if(p != null)
    {
        System.out.println("Enter new stock quantity:");
        stockQuantity = sc.nextInt();

        p.updateStock(stockQuantity);
    }

    break;
}
                            
                    case 10:
                        {
                            System.out.println("Thankyou for visiting");
                            break;
                        }
            
                default:
                    System.out.println("enter the valid input");
                    break;
            }
            


       }while(ch!=10);

       sc.close();
    }

}