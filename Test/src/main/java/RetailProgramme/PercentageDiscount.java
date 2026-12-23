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
public class PercentageDiscount implements Discount
{   // Variables 
    private double  percentageValue;
    private LocalDateTime expirydate;
    
    
    // First constructor
    public PercentageDiscount(double percentageValue) {
        this.percentageValue= percentageValue;
        
    }
    // Second constructor
    public PercentageDiscount(double percentageValue, DiscountDuration discountDuration) {
        this(percentageValue);
        expirydate = discountDuration.toExpiryLocalDateTime();
    }
    

    @Override
    public double priceAfterDiscount(double originalPrice) {
        originalPrice = originalPrice -(originalPrice * percentageValue/100);
        
        return  originalPrice;
    }

    @Override
    public String getDiscountValue() {
       
        return percentageValue+"%";
    }
    
    

//    @Override
//    public double setLimitedDiscount(double originalPrice, DiscountDuration discountDuration) {
//        
//        expirydate = discountDuration.toExpiryLocalDateTime();
//        return priceAfterDiscount(originalPrice);
//    }
    @Override
    public String expiryDate() {
    // Tenary operators if() ? ifTrue        :         ifFalse
     return expirydate!=null ? expirydate.toString(): "No expiry date";
    }

    @Override
    public boolean isValid() {
        //LocalDateTime.now().isBefore(expirydate) || LocalDateTime.now().isEqual(expirydate)
      return  expirydate==null||!LocalDateTime.now().isAfter(expirydate);
    }
    
    
    
    
    
}
