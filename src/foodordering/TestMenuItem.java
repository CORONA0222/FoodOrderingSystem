/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodordering;

/**
 *
 * @author kavin
 */
public class TestMenuItem {

    public static void main(String[] args) {

        // Create a Food object
        MenuItem f1 = new Food(101, "Burger", 650);

        // Create a Drink object
        MenuItem d1 = new Drink(201, "Coca Cola", 250);

        // Display food details
        System.out.println(f1.getName());
        System.out.println(f1.calculatePrice(2));

        // Display drink details
        System.out.println(d1.getName());
        System.out.println(d1.calculatePrice(3));
    }
}