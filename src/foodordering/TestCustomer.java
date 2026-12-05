/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodordering;

/**
 *
 * @author kavin
 */
public class TestCustomer {
    public static void main(String[] args) {

        // Create a customer object
        Customer c1 = new Customer(
                "Raveen",
                "0771234567",
                "Colombo"
        );

        // Display customer details
        c1.displayDetails();

        // Update the delivery address
        c1.setAddress("Kandy");

        // Display the updated address
        System.out.println("New Address : " + c1.getAddress());
    }
}
