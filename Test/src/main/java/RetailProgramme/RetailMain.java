/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package RetailProgramme;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.Period;
import java.util.HashSet;

/**
 *
 * @author omar
 */
public class RetailMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
         HashSet<Double> pridces = new HashSet<Double>();
         pridces.add(2.5);
         Product p0= new Product.ProductBuilder("JK", 12.5).setQuantity(5).build();
         Inventory.addToInventory(p0);
          Product p1 = new Product.ProductBuilder("Shampoo", 125.5).build();
         Inventory.addToInventory(p1);
          Product p2 = new Product.ProductBuilder("Hair mask", 45.1).build();
         Inventory.addToInventory(p2);
          Product p3 = new Product.ProductBuilder("Hair conditioner", 74.9).build();
         Inventory.addToInventory(p3);
          System.out.println(Inventory.numberOfProducts());
          System.out.println(Inventory.priceOfExistingProductsInInventory());
//          System.out.println(Inventory.productsInInventory());
          ValueDiscount d = new ValueDiscount(5);
          Product p4 = new Product.ProductBuilder("Milk", 40).setCostPrice(30).setQuantity(10).setDiscount(d).build();
         Inventory.addToInventory(p4);
          DiscountDuration duration = new DiscountDuration(Period.of(0, 1, 0), Duration.ofHours(24));
          PercentageDiscount d2 = new PercentageDiscount(5.5,duration);
          Product p5 = new Product.ProductBuilder("Juhayna N&G Milk", 70).setCostPrice(50).setQuantity(9).setDiscount(d2).build();
         Inventory.addToInventory(p5);
          System.out.println(Inventory.numberOfProducts());
          System.out.println(Inventory.priceOfExistingProductsInInventory());
          System.out.println(Inventory.productsInInventory());
          System.out.println(p4.applyDiscount());
          System.out.println(d.isValid() );
          System.out.println(p5.applyDiscount());
          System.out.println(d2.isValid()+ " "+d2.expiryDate());
          System.out.println(Settings.s);
          System.out.println(Inventory.totalEstimatedRevenue());
          System.out.println(Inventory.getLowStock(10));
          Cart d9 = new Cart();
          d9.addToCart(p5, 5);
          d9.addToCart(p5, 1);
          System.out.println(d9.totalPrice());
          d9.removeFromCart(p5);
          System.out.println(d9.totalPrice());
          File f = new File("/home/omar/Videos/Camera");
//          Settings.saveTXT(Inventory.getInventory(), f);
            System.out.println(f.mkdir());
            System.out.println(f.isDirectory());
//          System.out.println(Cart.);
          
          
          
        

       
    }

}
