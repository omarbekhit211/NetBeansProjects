/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package RetailProgramme;

import java.util.ArrayList;
import java.util.HashSet;


enum status{AVIALABLE,PURCHASED,BOOKED, LOW_QTY, HIGH_QTY};
/**
*@version 0.1
*@author omar
*@since 2026-9-20
 **/
 class Inventory 
{  
  Product products;
  private static ArrayList<Product> Inventory= new ArrayList<>();
  private static HashSet<Product> Inventory2 = new HashSet<>();
//  public static 
  
 public static void addToInventory(Product p)
 { 
     Inventory.add(p);
     
 }
 public static void removeFromInventory(Product p)
 {
     Inventory.remove(p);
 } 
public static double priceOfExistingProductsInInventory()
{ double totalPrice=0;
   for (Product product : Inventory){ totalPrice+=product.getSellingPrice();}
   // Another way
//   double totak = Inventory.stream().mapToDouble(Product :: getPrice).sum();

    return totalPrice;
}
public static int numberOfProducts()
{
   return Inventory.size();
}
public static int indexOfProduct(Product p)
{
   return Inventory.indexOf(p);
}
//public static int indexOfProduct(Product p)
//{
//   return Inventory.indexOf(p);
//}
/**
 * This method calc the totalEstimatedRevenue by minus (sellingPrice from costingPrice) then it multiply to its QTY
 * Note: Make sure to write costingPrice to use efficiently
 * @return double
 */
public static double totalEstimatedRevenue()
{   int count=0;
    double totalRevenue=0.0;
    for (Product p : Inventory)
    { if(p.getCostPrice()==0.0){ count++; } 
      totalRevenue +=p.getEstimatedTotalRevenue();
      
    }if(count >=1){
    if(count ==1)System.out.println("Note: there's"+ count+ " Product hasn't costing Price"); 
    System.out.println("Note: there's "+ count+ " Products hasn't costing Price"); }
    return totalRevenue;
}
/**
This method returns an ArrayList of products that have low stock. 
@param QTY refer to integer lower to this number it mean the stock is low
@return Arraylist<Product>

**/
public static ArrayList<Product> getLowStock(int QTY)
{ int count= 0;
  ArrayList<Product> arrayList= new ArrayList<>();
  for(Product p : Inventory)
  {
      if(p.getQuantity()==0){count++;}
      else if(p.getQuantity()<QTY){arrayList.add(p);}
  }
    if(count>=1)
    {
      if(count ==1)System.out.println("Note: there's"+ count+ " Product hasn't Quantity");
      
    }
    return  arrayList;
}

 
public static String productsInInventory()
{ 
    return Inventory.toString();
}

    public static ArrayList<Product> getInventory() {
        return Inventory;
    }




    

   

  

}
