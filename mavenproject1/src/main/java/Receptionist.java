
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author omar
 */
public class Receptionist extends Employee{
  Customer customer;
  Room room;
  Receptionist createdBy;
    ArrayList<Receptionist> reservations= new ArrayList<>();
  
    public Receptionist(String fullname, String email, String phone, String password) {
        super(fullname, email, phone, password);
       
        
    }
    public Reservation makeReservation(Customer customer,Room room, String status, LocalDate reservationDate, Period stayDuration )
    {    Reservation newReservation = new Reservation(customer, room, status, reservationDate, stayDuration, this);
        
        System.out.println("The reserve set successfully by "+this.getFullname());
        return newReservation;
    }

    @Override
    public String getRole() {
      return "Staff";
    }
    
    

    
}
