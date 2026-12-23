//package com.mycompany.mavenproject3;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


/**
 *
 * @author omar*/

import java.util.ArrayList;
import java.util.UUID;
//class 1
public class hotel {
    //من اول هنا lists للبيانات اللي بتقول الاوض المتاحه و النزلاء
    ArrayList<Integer> rooms = new ArrayList<>();
    // الليسته دي مربوطه ي كلاس guest بحيث مجرد يظهر الid بتعها يتخزن هنا فورا
    ArrayList<String> guests = new ArrayList<>();


    //  من اول هنا methods نضيف و نشيل بيانات في كل ليسته اكن عندما داتا بيز حقيقيه و overloading
    void addroom() {
        for (int i = 0; i < 200; i++) {
            rooms.add(i);
        }
    }

    public void addroom(int r) {
        rooms.add(r);
    }

    public void removerooms(int r) {
        rooms.remove(r);
    }


    //class 2
    public class Guest {
        // Private fields for encapsulation
        private String guestId;
        private String firstName;
        private String lastName;
        private String email;
        private String phoneNumber;

        // Constructor
        public Guest(String firstName, String lastName, String email, String phoneNumber) {
            // Generate a unique ID automatically
            this.guestId = UUID.randomUUID().toString().substring(0, 2);
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.phoneNumber = phoneNumber;

        }

        // Getters and Setters
        public String getGuestId() {
            return guestId;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public void setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }



        // A helper method to display guest info easily
        @Override
        public String toString() {
            guests.add(guestId);
            return String.format("Guest [ID: %s | Name: %s %s | Email: %s]",
                    guestId, firstName, lastName, email);
        }
    }

    // class 3
    public abstract class Room {

        // basic info
        protected int roomNumber;
        protected double pricePerNight;
        protected boolean isAvailable;
        protected int numberOfPersons;

        // constructor
        public Room(int roomNumber, double pricePerNight, int numberOfPersons) {
            this.pricePerNight = pricePerNight;
            this.numberOfPersons = numberOfPersons;
            this.isAvailable = false;
            for (int i = 0; i < rooms.size(); i++) {
                if (rooms.get(i) == roomNumber) {
                    this.isAvailable = true;
                    this.roomNumber = roomNumber;
                    break;
                }
            }
        }

        // getter room number
        public int getRoomNumber() {
            return roomNumber;
        }

        // setter room number
        public void setRoomNumber(int roomNumber) {
            for (int i = 0; i < rooms.size(); i++) {
                if (rooms.get(i) == roomNumber) {
                    this.isAvailable = true;
                    this.roomNumber = roomNumber;
                    break;
                }
            }
        }

        // getter price
        public double getPricePerNight() {
            return pricePerNight;
        }

        // setter price
        public void setPricePerNight(double pricePerNight) {
            this.pricePerNight = pricePerNight;
        }

        // getter persons
        public int getNumberOfPersons() {
            return numberOfPersons;
        }

        // setter persons
        public void setNumberOfPersons(int numberOfPersons) {
            this.numberOfPersons = numberOfPersons;
        }

        // display info
        public void displayRoomInfo() {
            System.out.println("Room Number: " + roomNumber);
            System.out.println("Price Per Night: " + pricePerNight);
            System.out.println("Number Of Persons: " + numberOfPersons);
            System.out.println("Available: " + isAvailable);
        }
    }

    public class SingleRoom extends Room {
        // inheritance 1
        public SingleRoom(int roomNumber, double pricePerNight, int numberOfPersons) {
            super(roomNumber, pricePerNight, numberOfPersons);
            for (int i = 0; i < rooms.size(); i++) {
                if (rooms.get(i) == roomNumber) {
                    this.roomNumber = roomNumber;
                    isAvailable = true;
                }
            }
            // check limit
            if (numberOfPersons > 1) {
                System.out.println("Warning: Single Room max is 1 person.");
                this.numberOfPersons = 1;
            }
        }

        @Override
        public void displayRoomInfo() {
            System.out.println("Single Room");
            super.displayRoomInfo();
        }
    }

    public class DoubleRoom extends Room {
        //inheritance 2
        public DoubleRoom(int roomNumber, double pricePerNight, int numberOfPersons) {
            super(roomNumber, pricePerNight, numberOfPersons);
            for (int i = 0; i < rooms.size(); i++) {
                if (rooms.get(i) == roomNumber) {
                    this.roomNumber = roomNumber;
                    isAvailable=true;
                }
            }
            // check limit
            if (numberOfPersons > 2) {
                System.out.println("Warning: Double Room max is 2 persons.");
                this.numberOfPersons = 2;
            }
        }

        @Override
        public void displayRoomInfo() {
            System.out.println("Double Room");
            super.displayRoomInfo();
        }
    }

    // class 4
    public class Booking {
        // DATA
        boolean b = false;
        private String customerName;
        private int roomNumber;
        private int days;
        private int pricePerNight;
        private String roomtype;
        private String phonenumber;
        // Empty Constructor
        public Booking() {
        }

        // Parameterized Constructor
        public Booking(String c, int r, int d, int p, String rt) {
            for (int i = 0; i < rooms.size(); i++) {
                if (rooms.get(i) == r) {
                    this.roomNumber = r;
                    b = true;
                }
            }
            if (rt.equalsIgnoreCase("single") || rt.equalsIgnoreCase("double")) {
                this.roomtype = rt;
            } else {
                System.out.println("wrong type");
            }
            this.days = d;
            this.pricePerNight = p;
            this.customerName = c;
        }

        // Setter And Getter For All Data
        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public String getCustomerName() {
            return this.customerName;
        }


        public void setRoomNumber(int roomNumber) {
            this.roomNumber = roomNumber;
        }

        public int getRoomNumber() {
            return this.roomNumber;
        }

        public void setDays(int days) {
            this.days = days;
        }

        public int getDays() {
            return this.days;
        }

        public void setPhonenumber(String phonenumber) {
            this.phonenumber = phonenumber;
        }
        public String getPhonenumber(){
            return phonenumber;
        }
        public void setPricePerNight(int pricePerNight) {
            this.pricePerNight = pricePerNight;
        }

        public int getPricePerNight() {
            return this.pricePerNight;
        }

        public void setRoomtype(String rt) {
            if (rt.equalsIgnoreCase("single") || rt.equalsIgnoreCase("double")) {
                this.roomtype = rt;
            } else {
                System.out.println("wrong room type");
            }
        }

        public String getRoomType() {
            return roomtype;
        }


        //Method To Print Invoice
        public void printInvoice() {
            System.out.println("======= Invoice =======");
            System.out.println("Customer: " + customerName);
            System.out.println("guest id: " + guests.get(0));
            System.out.println("phone: " + phonenumber);
            System.out.println("Room Number: " + roomNumber);
            System.out.println("Room type: :" + roomtype);
            System.out.println("The period: " + days + " Days");
            System.out.println("==========================");
        }
    }

    //class 5
    public class Payment {
        // Instance fields
        private int paymentId;
        private int bookingId;
        private double roomCharge;
        private double serviceCharge;
        private double taxAmount;
        private double finalAmount;
        private String paymentMethod;
        private double subtotal;
        private int days;
        // Constructor
        public Payment(int days,int paymentId, int bookingId, double roomCharge, double serviceCharge, String paymentMethod) {
            this.days=days;
            this.paymentId = paymentId;
            this.bookingId = bookingId;
            this.roomCharge = roomCharge;
            this.serviceCharge = serviceCharge;
            this.paymentMethod = paymentMethod;
        }

        // to calculateFinalAmount

        public void calculateFinalAmount() {
            double subtotal = this.roomCharge + this.serviceCharge;
            this.taxAmount = subtotal * 0.14;
            this.finalAmount = (subtotal + this.taxAmount)*days;
        }

        // method to read final result
        public void showInvoice() {
            System.out.println("Payment Id:" + paymentId);

            System.out.println("Total Price :" + finalAmount);

        }
    }

    //class 6 asks u for ur opinion on ur experience
    public class review {
        private int rate;
        private String comment;

        void rev(int rate) {
            System.out.println("rate ur experience from 0 to 10: " + (int)rate);
            // loop so it wont stop until rate >0 , <10
            while (true) {
                if (rate > 10 || rate < 0) {
                    System.out.println("rate ur experience from 0 to 10: " + rate);
                }
                if (rate > 0 || rate < 10) {
                    System.out.println("thanks for rating");
                    this.rate = rate;
                    break;
                }
            }
        }

        public void com(String comment) {
            System.out.println("enter comment on ur experience: " + comment);
        }
    }
}
public class Mavenproject3 {
     static void main(String[] args) {
         
        hotel h = new hotel();
        h.addroom();
        h.addroom(999);
        h.removerooms(177);

        // guest out
        hotel.Guest g = h.new Guest("a", "b", "....@gmail", "011");


        g.setEmail("....@gmail");
        g.setFirstName("a");
        g.setLastName("b");
        g.setPhoneNumber("011");
        g.getEmail();
        g.getFirstName();
        g.getLastName();
        g.getGuestId();
        g.getPhoneNumber();
        System.out.println(g.toString());
        //-----------------------


        // room out
        hotel.SingleRoom sr = h.new SingleRoom(78, 1000, 1);
        sr.setNumberOfPersons(1);
        sr.getNumberOfPersons();
        sr.setPricePerNight(1000);
        sr.getNumberOfPersons();
        sr.displayRoomInfo();
        sr.setRoomNumber(78);
        sr.getRoomNumber();
        //----------------------------


        // booking out
        hotel.Booking b = h.new Booking();
        hotel.Booking b2 = h.new Booking("a b", 78, 3, 1000, "single");
        b.setCustomerName("a b");
        b.getCustomerName();
        b.setRoomNumber(78);
        b.getRoomNumber();
        b.setDays(3);
        b.getDays();
        b.setRoomtype("single");
        b.getRoomType();
        b.setPhonenumber("011");
        b.getPhonenumber();
        b.printInvoice();
        // payment out
        hotel.Payment p = h.new Payment(3, 32, 59, 1000, 250, "visa");
        p.calculateFinalAmount();
        p.showInvoice();
        //----------------

        // reviews out
        hotel.review rv = h.new review();
        rv.rev(10);
        rv.com("زي الفل");

        h.removerooms(78);
    }
}


    public static void main(String[] args) {
        System.out.println("Hello World!");
    }

