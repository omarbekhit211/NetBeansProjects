/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RetailProgramme;

/**
 *
 * @author omar
 */
public interface  Discount {
   // calc price after discount
    public double priceAfterDiscount(double originalPrice);
    
    public String getDiscountValue();
   
    public String expiryDate(); 
    public boolean isValid();
    
//    public void removeDiscount();
          
                            }
