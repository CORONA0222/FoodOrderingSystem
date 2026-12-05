/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodordering;

/**
 *
 * @author kavin
 */
// CartItem class
public class CartItem {

    // Private attributes
    private MenuItem item;
    private int quantity;

    // Parameterized constructor
    public CartItem(MenuItem item, int quantity) {

        this.item = item;
        this.quantity = quantity;
    }

    // Getter method for the item
    public MenuItem getItem() {
        return item;
    }

    // Getter method for quantity
    public int getQuantity() {
        return quantity;
    }

    // Setter method to update quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Calculate the total price
    public double getTotal() {
        return item.calculatePrice(quantity);
    }

    // Display cart item details
    public void displayDetails() {

        System.out.println("Food Name : " + item.getName());
        System.out.println("Unit Price : " + item.getPrice());
        System.out.println("Quantity : " + quantity);
        System.out.println("Total : " + getTotal());
    }
}
