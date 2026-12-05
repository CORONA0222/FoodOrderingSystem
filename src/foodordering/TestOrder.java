/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodordering;

/**
 *
 * @author kavin
 */
public class TestOrder {

    public static void main(String[] args) {

        // Create food and drink objects
        Food f1 = new Food(101, "Burger", 650);
        Food f2 = new Food(102, "Pizza", 1200);
        Drink d1 = new Drink(201, "Coca Cola", 250);

        // Create customer object
        Customer c1 = new Customer(
                "Raveen",
                "0771234567",
                "Colombo"
        );

        // Create shopping cart
        Cart cart = new Cart();

        // Add items to the cart
        cart.addItem(f1, 2);
        cart.addItem(f2, 1);
        cart.addItem(d1, 3);

        // Create an order
        Order o1 = new Order(1001, c1, cart);

        // Display confirmed order
        o1.displayOrder();

        // Clear shopping cart
        cart.clearCart();

        // Test whether the order still exists
        System.out.println("Cart Total : "
                + cart.calculateTotal());

        System.out.println("Confirmed Order Total : "
                + o1.calculateFinalTotal());
    }
}

