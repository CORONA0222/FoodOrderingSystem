/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodordering;

/**
 *
 * @author kavin
 */


// Child class
public class Drink extends MenuItem {

    // Parameterized constructor
    public Drink(int id, String name, double price) {

        // Call the parent class constructor
        super(id, name, price);
    }

    // Method overriding
    @Override
    public double calculatePrice(int quantity) {

        // Calculate the total price of drinks
        return getPrice() * quantity;
    }

}