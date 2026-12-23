/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RetailProgramme;

import java.time.LocalDateTime;

/**
 *
 * @author omar
 */
public class ValueDiscount implements  Discount{
    private double discountValue;
    
    private LocalDateTime expiryDate ;
    
    public ValueDiscount(double discountValue) {
        this.discountValue= discountValue;
    }
    public ValueDiscount(double discountValue, DiscountDuration discountDuration) {
        this(discountValue);
        expiryDate= discountDuration.toExpiryLocalDateTime();
    }
    // Work with temporay or permanent
    @Override
    public double priceAfterDiscount(double originalPrice) {
        originalPrice= originalPrice - discountValue;
        return originalPrice; 
    }
    
    public String expiryDate(){return (expiryDate()!=null)? expiryDate():"no expiry date";}

    @Override
    public boolean isValid() {
        return  expiryDate == null||!LocalDateTime.now().isAfter(expiryDate);
    }

    @Override
    public String getDiscountValue() {
        
        return discountValue+" EGP";
    }
    
    
    
    
    
    
}
