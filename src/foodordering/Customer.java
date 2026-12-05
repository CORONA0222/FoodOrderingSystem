/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodordering;

/**
 *
 * @author kavin
 */

// Customer class
public class Customer {

    // Private attributes
    private String name;                    // Encaptulation part
    private String phone;
    private String address;

    // Parameterized constructor
    public Customer(String name, String phone, String address) {
                                            
        this.name = name;
        this.phone = phone;
        this.address = address;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Method to display customer details
    public void displayDetails() {

        System.out.println("Customer Name : " + name);
        System.out.println("Phone Number : " + phone);
        System.out.println("Address : " + address);
    }
}
