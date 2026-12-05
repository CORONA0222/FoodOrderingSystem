/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodordering;

/**
 *
 * @author kavin
 */
// this is the parent classpackage foodordering;

// Abstract parent class
public abstract class MenuItem {

    // Private attributes
    private int id;
    private String name;
    private double price;

    // Parameterized constructor
    public MenuItem(int id, String name, double price) {

        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Setter methods
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Abstract method to calculate total price       
    public abstract double calculatePrice(int quantity);
        // this method will be used to calculate the pricess of an selected item....

    

// Child class
public class Food extends MenuItem {

    // Parameterized constructor
    public Food(int id, String name, double price) {

        // Call the parent class constructor
        super(id, name, price);
    }

    // Method overriding
    @Override
    public double calculatePrice(int quantity) {

        // Calculate the total price of food
        return getPrice() * quantity;
    }

}
}