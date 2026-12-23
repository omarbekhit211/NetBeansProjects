/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package project2;

import java.util.ArrayList;

/**
 *
 * @author omar
 */
public interface fullAccess {
       // User
    public void registerUser(User u);
    public void removeUser(User u);
     // Reservation
    public void addReservation(Reservation reservation);
    public void removeReservation(Reservation reservation);
     public String getAllReservation_String();
     public ArrayList<Reservation> geAllReservation_Array();

    //Room
    public void addRoom(Room room);
    public void removeRoom(Room room);
    public Room findRoom(int capacity);
    
      public ArrayList<Room> getAllRooms_Array();
      public String getAllRooms_String();
    
}
