/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodordering;

/**
 *
 * @author kavin
 */


// Import ArrayList
import java.util.ArrayList;

// Cart class
public class Cart {

    // Store multiple CartItem objects
    private ArrayList<CartItem> items;

    // Constructor
    public Cart() {
        items = new ArrayList<CartItem>();
    }

    // Method to add an existing CartItem
    public void addItem(CartItem item) {
        items.add(item);
    }

    // Method overloading
    public void addItem(MenuItem item, int quantity) {

        CartItem c1 = new CartItem(item, quantity);

        items.add(c1);
    }

    // Getter method
    public ArrayList<CartItem> getItems() {
        return items;
    }

    // Method to update quantity
    public void updateQuantity(int index, int quantity) {

        items.get(index).setQuantity(quantity);
    }

    // Method to remove an item
    public void removeItem(int index) {

        items.remove(index);
    }

    // Method to calculate grand total
    public double calculateTotal() {

        double total = 0;

        for (int i = 0; i < items.size(); i++) {

            total = total + items.get(i).getTotal();
        }

        return total;
    }

    // Method to display all cart items
    public void displayCart() {

        for (int i = 0; i < items.size(); i++) {

            items.get(i).displayDetails();

            System.out.println("----------------");
        }

        System.out.println("Grand Total : " + calculateTotal());
    }

    // Method to clear the cart
    public void clearCart() {

        items.clear();
    }
}
