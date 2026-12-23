/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RetailProgramme;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/**
 *
 * @author omar
 */
public  class Cart {
   
    ArrayList<CartItem> productsInCart = new ArrayList<>();
    LinkedHashMap<Product, CartItem> linkedHashMap = new LinkedHashMap<>();

//    public Cart(Product p, int QTY) {
//        this.p = p;
//        this.QTY = QTY;
//        capturePrice = p.getSellingPrice();
//    }
    
    public void addToCart(Product p, int QTY)
    {   
        if(linkedHashMap.containsKey(p)){CartItem Item = linkedHashMap.get(p);Item.increaseQTY(QTY); linkedHashMap.put(p, Item);return;}
        else{
        CartItem item = new CartItem(p, QTY);
         linkedHashMap.put(p, item);}
//        return productsInCart.add(item);
    }
    public void  removeFromCart(Product p)
    {   
          linkedHashMap.remove(p);
//        for(CartItem c : productsInCart){if(c.getProduct().equals(p)){productsInCart.remove(c);return true;}}
//       return false;
    }
    
    public double totalPrice()
    { double total=0;
        
     for(CartItem c: linkedHashMap.values() ){ total += c.getSubTotal();}
        return total;
    }  
    
}
