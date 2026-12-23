

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author omar
 */
public class Customer extends User
{   
    final protected int customer_id= getUser_id();
    public Customer(String fullname, String email, String phone, String password) {
        super(fullname, email, phone, password);
    }

  
    
    /**
     *
     * @return
     */

    @Override
    public String getRole() {
        return  "User";
    }

  

   
    
}
