Student Record Class

public class StudentRecord {
    
    // 1. Fields (Attributes) to store student details
    private String studentID;
    private String name;
    private String course;

    // 2. Constructor to initialize the fields when an object is created
    public StudentRecord(String studentID, String name, String course) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    // 3. Method to print the student details
    public void displayInfo() {
        System.out.println(" Student Details ");
        System.out.println("Student ID : " + studentID);
        System.out.println("Name       : " + name);
        System.out.println("Course     : " + course);
        
    }

    // Main method to test the class (Optional, but good for demonstrating how it works)
    public static void main(String[] args) {
        // Creating a new StudentRecord object
        StudentRecord student1 = new StudentRecord("S10293", "Jane Doe", "Computer Science");
        
        // Calling the displayInfo method to print the details
        student1.displayInfo();
    }
}




ii) Student App Class

import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Course: ");
        String course = input.nextLine();

        // Create object
        StudentRecord student = new StudentRecord(id, name, course);

        // Call method
        System.out.println("\nStudent Details:");
        student.displayInfo();

        input.close();
    }
}
i)Vehicle Base Class

class Vehicle {
    // Fields to store vehicle details (protected so subclasses can access them if needed)
    protected String brand;
    protected String model;
    protected int year;

    // Constructor to initialize the fields when an object is created
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Method to print the vehicle details
    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

ii)The Car Subclass

class Car extends Vehicle {
    // Additional field specific to Car
    private String fuelType;

    // Constructor that initializes all fields, including those inherited from Vehicle
    public Car(String brand, String model, int year, String fuelType) {
        // The 'super' keyword calls the parent class (Vehicle) constructor
        super(brand, model, year); 
        this.fuelType = fuelType;
    }

    // Overriding the displayDetails method to include the fuel type
    @Override
    public void displayDetails() {
        // Calls the displayDetails method from the parent Vehicle class first
        super.displayDetails(); 
        // Then prints the additional Car-specific detail
        System.out.println("Fuel Type: " + fuelType);
    }
}

iii)The Showroom Class

import java.util.Scanner;

public class Showroom {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Enter Vehicle Information ");
        
        // Prompting the user for input
        System.out.print("Enter the car brand: ");
        String brand = scanner.nextLine();

        System.out.print("Enter the car model: ");
        String model = scanner.nextLine();

        System.out.print("Enter the car year: ");
        int year = scanner.nextInt();
        
        // Consume the leftover newline character from nextInt()
        scanner.nextLine(); 

        System.out.print("Enter the fuel type (e.g., Petrol, Diesel, Electric): ");
        String fuelType = scanner.nextLine();

        // Instantiating a Car object using the user-provided data
        Car showroomCar = new Car(brand, model, year, fuelType);

        System.out.println("\n Vehicle Details ");
        
        // Calling the overridden method to display all details
        showroomCar.displayDetails();

        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
