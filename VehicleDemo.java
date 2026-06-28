import java.util.Scanner;

public class VehicleDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter car brand: ");
        String carBrand = input.next();
        System.out.print("Enter car doors: ");
        int carDoors = input.nextInt();
        Car car = new Car(carBrand, carDoors);
        car.displayInfo();
        
        System.out.print("Enter bicycle type: ");
        String bikeType = input.next();
        System.out.print("Enter bicycle gears: ");
        int bikeGears = input.nextInt();
        Bicycle bike = new Bicycle(bikeType, bikeGears);
        bike.displayInfo();
        
        input.close();
    }
}

class Vehicle {
    String brand;
    
    Vehicle(String brand) {
        this.brand = brand;
    }
    
    void displayInfo() {
        System.out.println("Brand: " + brand);
    }
}

class Car extends Vehicle {
    int doors;
    
    Car(String brand, int doors) {
        super(brand);
        this.doors = doors;
    }
    
    void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car");
        System.out.println("Doors: " + doors);
    }
}

class Bicycle extends Vehicle {
    int gears;
    
    Bicycle(String brand, int gears) {
        super(brand);
        this.gears = gears;
    }
    
    void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Bicycle");
        System.out.println("Gears: " + gears);
    }
}