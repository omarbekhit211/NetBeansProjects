/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RetailProgramme;

/**
 * Represents a single line item within a customer's shopping cart or invoice.
 * <p>
 * Holds reference to the selected {@link Product}, the requested quantity,
 * and captures a snapshot of the unit price at the time of addition to ensure
 * data integrity against future catalog price changes.
 * </p>
 * 
 * @author omar
 * @version 1.0
 * @since 2026-09-20
 */
public class CartItem {
     private Product p;
    private int QTY;
    private double capturePrice;
/**
     * Constructs a new {@code CartItem} with the specified product and quantity,
     * immediately capturing the current selling price.
     * 
     * @param p the {@link Product} being purchased
     * @param QTY the quantity of the product to add
     */
    public CartItem(Product p, int QTY) {
        this.p = p;
        this.QTY = QTY;
        capturePrice= p.getSellingPrice();
    }
    /**
     * Retrieves the product associated with this item.
     * 
     * @return the {@link Product} instance
     */
     
    public Product getProduct()
    {
        return p;
    }
    /**
     * Calculates the subtotal for this specific line item
     * (captured unit price multiplied by quantity).
     * 
     * @return the subtotal amount as a double
     */
    public double getSubTotal()
    {
        return p.getSellingPrice()*QTY;
    }
    public int getQTY()
    {
        return QTY;
    }
    public void increaseQTY(int QTY)
    {
       this.QTY+= QTY;
    }
    public double getUnitPrice()
    {
        return p.getSellingPrice();
    }

}
