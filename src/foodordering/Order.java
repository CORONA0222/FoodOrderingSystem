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

// Order class
public class Order {

    // Private attributes
    private int orderId;
    private Customer customer;
    private ArrayList<CartItem> orderItems;
    private double deliveryFee;

    // Parameterized constructor
    public Order(int orderId, Customer customer, Cart cart) {

        this.orderId = orderId;
        this.customer = customer;
        this.deliveryFee = 200.0;

        // Create a separate list for the order
        orderItems = new ArrayList<CartItem>();

        // Copy selected items from the shopping cart
        for (int i = 0; i < cart.getItems().size(); i++) {

            CartItem item = cart.getItems().get(i);

            // Create a new CartItem for this order
            CartItem newItem = new CartItem(
                    item.getItem(),
                    item.getQuantity()
            );

            orderItems.add(newItem);
        }
    }

    // Getter method for order ID
    public int getOrderId() {
        return orderId;
    }

    // Getter method for customer
    public Customer getCustomer() {
        return customer;
    }

    // Getter method for delivery fee
    public double getDeliveryFee() {
        return deliveryFee;
    }

    // Calculate food and drink total
    public double calculateSubtotal() {

        double total = 0;

        for (int i = 0; i < orderItems.size(); i++) {

            total = total + orderItems.get(i).getTotal();
        }

        return total;
    }

    // Calculate final amount with delivery fee
    public double calculateFinalTotal() {

        return calculateSubtotal() + deliveryFee;
    }

    // Display confirmed order details
    public void displayOrder() {

        System.out.println("===== ORDER DETAILS =====");

        System.out.println("Order ID : " + orderId);

        // Display customer details
        customer.displayDetails();

        System.out.println("------------------------");

        // Display all ordered items
        for (int i = 0; i < orderItems.size(); i++) {

            orderItems.get(i).displayDetails();

            System.out.println("----------------");
        }

        System.out.println("Subtotal : " + calculateSubtotal());

        System.out.println("Delivery Fee : " + deliveryFee);

        System.out.println("Final Total : " + calculateFinalTotal());

        System.out.println("Payment : Cash on Delivery");

        System.out.println("Order Confirmed!");
    }
}