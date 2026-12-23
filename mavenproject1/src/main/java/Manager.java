
import java.util.ArrayList;







/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author omar
 */
public class Manager extends Employee{
//    SystemManagement forManager= new SystemManagement();
        ArrayList<User> usersDatebase= new ArrayList<>();
    ArrayList<Room> allRooms= new ArrayList<>();
    ArrayList<Reservation> allReservations= new ArrayList<>();
   
    
    
    public Manager(String fullname, String email, String phone, String password) {
        super(fullname, email, phone, password);
        salary+=7000;
//        if(number_of_users!=1){   return;}
    }
    
    
    public void registerUser(User u)
    { usersDatebase.add(u);
        System.out.println("The object add Successfully");
    }
    public void removeUser(User u)
    {
        usersDatebase.remove(u);
        System.out.println("The object removed Successfully");
    }

       public void addReservation(Reservation reservation)
    {
        allReservations.add(reservation);
        System.out.println("The reservation saved to  the database successfully");
    }
    public void removeReservation(Reservation reservation)
    {
        allReservations.remove(reservation);
        System.out.println("The reservation deleted from the database successfully");
    }
    
      public void addRoom(Room room)
    {
        allRooms.add(room);
        System.out.println("The room saved to the database successfully");
     
    
    }
      
      public void removeRoom(Room room)
    {
        allRooms.remove(room);
        System.out.println("The room removed from the database successfully");
     
    
    }
      
        public String allRooms(){ return allRooms.toString();}
    public String allReservation(){ return allReservations.toString();}
    
    
    
    
    
    
//    public void addRoom(Room room)
//    {
//        forManager.addRoom(room);
//    }
//    public void removeRoom(Room room)
//    {
//        forManager.removeRoom(room);
//    }
//    
           
//    public void  addUser(User user){user= new User(fullname, email, phone, password);}
    
    @Override
     public String getRole()
     {
         return "Adminstrator";
     }
    

   
    
}
