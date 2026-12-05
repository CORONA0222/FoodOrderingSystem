/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodordering;

/**
 *
 * @author kavin
 */
public class TestCartItem {
    
    public static void main(String[] args) {

        // Create a food object
        Food f1 = new Food(101, "Burger", 650);

        // Create a cart item object
        CartItem c1 = new CartItem(f1, 3);

        // Display details
        c1.displayDetails();

        // Change the quantity
        c1.setQuantity(5);

        // Display updated details
        System.out.println("New Quantity : " + c1.getQuantity());

        System.out.println("New Total : " + c1.getTotal());
    }
}

