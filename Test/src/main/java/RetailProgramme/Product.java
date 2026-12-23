/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RetailProgramme;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author omar
 */

    class Product implements  Serializable
    {
        private String name;
        // use bigDecimal instead
        private double sellingPrice;
        private double costPrice;
        private int quantity;
        private String description;
        private Discount d;
//        private enum typeOfQTY{m,kg};
//        private typeOfQTY;
        
        
        
        
//String name, double sellingPrice, double costPrice, int quantity, String description, Discount d
        
        // use builder instead
    private Product(ProductBuilder builder)
    { 
       this.name = builder.name;
       this.sellingPrice=  builder.sellingPrice;
       this.costPrice=  builder.costPrice;
       this.quantity=  builder.quantity;
       this.description= ( builder.description!=null) ?  builder.description : "" ;
       this.d= builder.d;
      
//        Inventory.addToInventory(getObject());
        
    }
    
    // ==========================================
               // Setters and Getters
    // ==========================================
            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public double getSellingPrice() {
                return sellingPrice;
            }

            public void setSellingPrice(double sellingPrice)  {
               if (sellingPrice<=0){System.out.println("SellingPrice can't be less than or equal Zero"); }
               else
               {this.sellingPrice = sellingPrice;}
            }

            public double getCostPrice() {
                return costPrice;
            }

            public void setCostPrice(double costPrice) {
                if(costPrice>= sellingPrice){System.out.println("CostPrice can't be lower than or equal SellingPrice: "+ sellingPrice);}
                else{
                this.costPrice = costPrice;}
            }
 
            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public int getQuantity() {
                return quantity;
            }

            public void setQuantity(int quantity) {
                this.quantity = quantity;
            }
            
            public double getEstimatedRevenuePerProduct()
            {
                if(costPrice==0){return 0.0;}
                return (sellingPrice - costPrice);
            }
            public double getEstimatedTotalRevenue()
            {
                if(costPrice==0){return 0.0;}
            return (sellingPrice - costPrice)*quantity;}
     // ==========================================
           // Discount Management Methods
    // ==========================================
            public double applyDiscount()
            {
                if(d!=null && d.isValid()) return d.priceAfterDiscount(sellingPrice);
                return sellingPrice;
            }
            private void setDiscount(Discount d)
            {
                if(d!=null && d.isValid()) d.priceAfterDiscount(sellingPrice);
                
            }
            
           

            

//            public void setDiscount(double discount) {
//                if(discount<=0){System.out.println("Can't make dicountValue Zero or less than it");return;}
//                this.discount = discount;
//            }
     // ==========================================
                // Object Methods
    // ==========================================
            public final Product getObject(){return this;}

            @Override
            public String toString() {
                String info = "Products{" + "name=" + name + ", sellingPrice=" + sellingPrice + ", costPrice=" + costPrice + ", quantity=" + quantity + ", description =" + description ;
                if(d == null) return info +  ", discount = 0.0 }";
                return  info + ", discount =" +d.getDiscountValue() + "}";
            }

    public static class ProductBuilder{
           private String name;
        // use bigDecimal instead
        private double sellingPrice;
        private double costPrice=0.0;
        private int quantity;
        private String description;
        private Discount d;
        public ProductBuilder(String name, double sellingPrice)
        {
            this.name= name;
            this.sellingPrice= sellingPrice;
        }
        public ProductBuilder setCostPrice(double costPrice)
        {
            this.costPrice=costPrice;
            return this;
        }
        public ProductBuilder setQuantity(int quantity)
        {
            this.quantity=quantity;
            return this;
        }
        public ProductBuilder setDescription(String description)
        {
            this.description=description;
            return this;
        }
        public ProductBuilder setDiscount(Discount d)
        {
            this.d=d;
            return this;
        }
        public Product build(){return new Product(this);}
        }
                
    }

          
            
            
//            



        
    

