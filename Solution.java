import java.util.*;

class Laptop {
    String brand;
    String model;
    double price;
    int ramSize;

    // Constructor 1: No-argument constructor
    Laptop() {
        this.brand = "Unknown";
        this.model = "Generic Model";
        this.price = 0.0;
        this.ramSize = 4;
    }

    // Constructor 2: Partial parameterized constructor (brand, model)
    Laptop(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.price = 0.0;   // default
        this.ramSize = 4;   // default
    }

    // Constructor 3: Fully parameterized constructor
    Laptop(String brand, String model, double price, int ramSize) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.ramSize = ramSize;
    }

    // Method to display details
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("RAM Size: " + ramSize + "GB");
        System.out.println("------------------------");
    }


    public static void main(String[] args) {
        // Object using no-argument constructor
        Laptop laptop1 = new Laptop();

        // Object using partial parameterized constructor
        Laptop laptop2 = new Laptop("Dell", "Inspiron 15");

        // Object using fully parameterized constructor
        Laptop laptop3 = new Laptop("Apple", "MacBook Pro", 150000.0, 16);

        // Display details of each laptop
        laptop1.displayDetails();
        laptop2.displayDetails();
        laptop3.displayDetails();
    }
    }

