/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodordering;

/**
 *
 * @author kavin
 */
public class TestCart {
    public static void main(String[] args) {

        // Create food and drink objects
        Food f1 = new Food(101, "Burger", 650);
        Food f2 = new Food(102, "Pizza", 1200);
        Drink d1 = new Drink(201, "Coca Cola", 250);

        // Create a shopping cart
        Cart cart = new Cart();

        // Create a CartItem object
        CartItem c1 = new CartItem(f1, 2);

        // Add using the first method
        cart.addItem(c1);

        // Add using the overloaded method
        cart.addItem(f2, 1);
        cart.addItem(d1, 3);

        // Display the shopping cart
        cart.displayCart();

        // Update burger quantity
        cart.updateQuantity(0, 3);

        System.out.println("Updated Total : "
                + cart.calculateTotal());

        // Remove Pizza
        cart.removeItem(1);

        System.out.println("After Removing Pizza : "
                + cart.calculateTotal());

        // Clear all items
        cart.clearCart();

        System.out.println("After Clearing Cart : "
                + cart.calculateTotal());
    }
}
