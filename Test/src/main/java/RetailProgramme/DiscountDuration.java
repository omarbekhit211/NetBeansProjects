/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RetailProgramme;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author omar
 */
public class DiscountDuration {
    private  LocalDateTime localDateTime= LocalDateTime.now();
    
    public DiscountDuration(Period p, Duration d)
    {
        
        localDateTime=localDateTime.plus(p).plus(d);
                    
    }
    public LocalDateTime toExpiryLocalDateTime()
    {
        return localDateTime;
    }

    @Override
    public String toString() {
         DateTimeFormatter dtf= DateTimeFormatter.ofPattern("EEEE, dd/MM(MMM)/yyyy | hh:mm:ss a");
        return "ExpiryDate{" + "=" + localDateTime.format(dtf) + '}';
    }
    
    
}
