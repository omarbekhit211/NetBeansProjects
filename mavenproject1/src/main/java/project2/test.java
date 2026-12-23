package project2;

import java.util.Scanner;

public class test {
    // إنشاء النظام المركزي مرة واحدة فقط
    static SystemManagement sys = new SystemManagement();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 1. إضافة بيانات افتراضية (Dummy Data) لكي نتمكن من تسجيل الدخول والتجربة
        setupInitialData();

        System.out.println("==========================================");
        System.out.println("   Welcome to Hotel Management System");
        System.out.println("==========================================");

        boolean isRunning = true;
        while (isRunning) {
            System.out.println("\n1. Login");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                handleLogin();
            } else if (choice.equals("2")) {
                System.out.println("Thank you for using our system. Goodbye!");
                isRunning = false;
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // دالة إضافة البيانات الافتراضية
    private static void setupInitialData() {
        // إنشاء مدير
        Manager admin = new Manager("Admin Name", "admin@hotel.com", "01011111111", "Admin@123", sys);
        // إنشاء موظف استقبال
        Receptionist recep = new Receptionist("Recep Name", "recep@hotel.com", "01122222222", "Recep@123", sys);
        // إنشاء عميل
        Customer cust = new Customer("Customer Name", "cust@hotel.com", "01233333333", "Cust@123", sys);
        
        // إنشاء بعض الغرف
        StandardRoom room1 = new StandardRoom("Single", false, 100.0, "Available", 2, sys);
        Suit suit1 = new Suit(2, 300.0, "Available", 4, sys);
    }

    // دالة تسجيل الدخول
    private static void handleLogin() {
        System.out.print("\nEnter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        User loggedInUser = null;
                    
        // البحث عن المستخدم في قاعدة البيانات المركزي 
        for (User u : sys.getAllUsers_Array()) {
            // نستخدم الدالة الجديدة checkPassword التي أضفناها
            if (u.getEmail().equalsIgnoreCase(email) && u.checkPassword(password)) {
                loggedInUser = u;
                break;
            }
        }

        if (loggedInUser != null) {
            System.out.println("\nLogin Successful! Welcome, " + loggedInUser.getFullname());
            // توجيه المستخدم للقائمة الخاصة به بناءً على دوره
            routeUser(loggedInUser);
        } else {
            System.out.println("\nLogin Failed! Invalid email or password.");
        }
    }

    // دالة توجيه المستخدم حسب صلاحياته
    private static void routeUser(User user) {
        String role = user.getRole();

        if (role.equals("Adminstrator")) {
            // تحويل User إلى Manager للوصول لدوال المدير
            showManagerMenu((Manager) user);
        } else if (role.equals("Staff")) {
            // تحويل User إلى Receptionist
            showReceptionistMenu((Receptionist) user);
        } else if (role.equals("User")) {
            showCustomerMenu((Customer) user);
        }
    }

    // ==========================================
    // قوائم المستخدمين (Menus)
    // ==========================================

    private static void showManagerMenu(Manager manager) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n============================");
            System.out.println("      MANAGER MENU");
            System.out.println("============================");
            System.out.println("1. View All Users");
            System.out.println("2. Add New Receptionist");
            System.out.println("3. View All Rooms");
            System.out.println("4. Add New Standard Room");
            System.out.println("5. Add New Suit");
            System.out.println("6. Find Room by Capacity");
            System.out.println("7. View All Reservations");
            System.out.println("8. Remove User");
            System.out.println("9. Remove Room");
            System.out.println("10. Logout");
            System.out.print("Choose an option: ");
            
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("\n--- All Users ---");
                    System.out.println(manager.getAllUsers_String());
                    break;
                    
                case "2":
                    System.out.println("\n--- Add New Receptionist ---");
                    System.out.print("Enter Full Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = scanner.nextLine();
                    System.out.print("Enter Password: ");
                    String pass = scanner.nextLine();
                    
                    // إنشاء الموظف. الكونستراكتور سيقوم بإضافته للنظام تلقائياً
                    Receptionist newRecep = new Receptionist(name, email, phone, pass, sys);
                    System.out.println("Receptionist added successfully.");
                    break;
                    
                case "3":
                    System.out.println("\n--- All Rooms ---");
                    System.out.println(manager.getAllRooms_String());
                    break;
                    
                case "4":
                    System.out.println("\n--- Add Standard Room ---");
                    System.out.print("Enter Price Per Night: ");
                    double stdPrice = Double.parseDouble(scanner.nextLine());
                    System.out.print("Enter Capacity: ");
                    int stdCap = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Bed Type (Single/Double): ");
                    String bedType = scanner.nextLine();
                    System.out.print("Has Balcony? (true/false): ");
                    boolean hasBalcony = Boolean.parseBoolean(scanner.nextLine());
                    
                    // إنشاء الغرفة وإضافتها
                    StandardRoom stdRoom = new StandardRoom(bedType, hasBalcony, stdPrice, "Available", stdCap, sys);
                    System.out.println("Standard Room added successfully.");
                    break;
                    
                case "5":
                    System.out.println("\n--- Add Suit ---");
                    System.out.print("Enter Price Per Night: ");
                    double suitPrice = Double.parseDouble(scanner.nextLine());
                    System.out.print("Enter Capacity: ");
                    int suitCap = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Number of Rooms in Suit: ");
                    int numRooms = Integer.parseInt(scanner.nextLine());
                    
                    Suit suitRoom = new Suit(numRooms, suitPrice, "Available", suitCap, sys);
                    System.out.println("Suit added successfully.");
                    break;
                    
                case "6":
                    System.out.println("\n--- Find Room ---");
                    System.out.print("Enter required capacity: ");
                    int cap = Integer.parseInt(scanner.nextLine());
                    Room foundRoom = manager.findRoom(cap);
                    if (foundRoom != null) {
                        System.out.println("Great! We found: " + foundRoom.toString());
                    }
                    break;
                    
                case "7":
                    System.out.println("\n--- All Reservations ---");
                    System.out.println(manager.getAllReservation_String());
                    break;
                    
                case "8":
                    System.out.println("\n--- Remove User ---");
                    System.out.print("Enter the Email of the user you want to remove: ");
                    String emailToRemove = scanner.nextLine();
                    
                    User userToRemove = null;
                    // البحث عن المستخدم باستخدام الإيميل
                    for (User u : manager.getAllUsers_Array()) {
                        if (u.getEmail().equalsIgnoreCase(emailToRemove)) {
                            userToRemove = u;
                            break;
                        }
                    }
                    
                    if (userToRemove != null) {
                        manager.removeUser(userToRemove);
                    } else {
                        System.out.println("User not found!");
                    }
                    break;
                    
                case "9":
                    System.out.println("\n--- Remove Room ---");
                    System.out.print("Enter the Room Number you want to remove: ");
                    int roomNumToRemove = Integer.parseInt(scanner.nextLine());
                    
                    Room roomToRemove = null;
                    // البحث عن الغرفة برقمها
                    for (Room r : manager.getAllRooms_Array()) {
                        if (r.getRoom_number() == roomNumToRemove) {
                            roomToRemove = r;
                            break;
                        }
                    }
                    
                    if (roomToRemove != null) {
                        manager.removeRoom(roomToRemove);
                    } else {
                        System.out.println("Room not found!");
                    }
                    break;

                case "10":
                    System.out.println("Logging out to Main Menu...");
                    loggedIn = false;
                    break;
                    
                default:
                    System.out.println("Invalid choice! Please select from 1 to 10.");
            }
        }
    }

    private static void showReceptionistMenu(Receptionist receptionist) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- Receptionist Menu ---");
            System.out.println("1. Find Room by Capacity");
            System.out.println("2. Make Reservation");
            System.out.println("3. View All Reservations");
            System.out.println("4. Logout");
            System.out.print("Choose option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter required capacity: ");
                    int cap = Integer.parseInt(scanner.nextLine());
                    Room found = receptionist.findRoom(cap);
                    if(found != null) {
                        System.out.println("Room found: " + found);
                    }
                    break;
                case "2":
                    System.out.println("Making a reservation (You need to implement the input steps here)...");
                    // ستحتاج هنا لطلب بيانات العميل وتاريخ الحجز لتمريرها لدالة makeReservation
                    break;
                case "3":
                    System.out.println(receptionist.getAllReservation_String());
                    break;
                case "4":
                    System.out.println("Logging out...");
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void showCustomerMenu(Customer customer) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. View My Profile");
            System.out.println("2. Logout");
            System.out.print("Choose option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println(customer.toString());
                    break;
                case "2":
                    System.out.println("Logging out...");
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
    
