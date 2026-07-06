// Parent Class
class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public void displayBrand() {
        System.out.println("Brand: " + brand);
    }
}

// Child Class: Car
class Car extends Vehicle {
    protected int doors;

    public Car(String brand, int doors) {
        super(brand);
        this.doors = doors;
    }

    public void displayDetails() {
        displayBrand();
        System.out.println("Number of Doors: " + doors);
    }
}

// Child Class: Truck
class Truck extends Vehicle {
    private int payload;

    public Truck(String brand, int payload) {
        super(brand);
        this.payload = payload;
    }

    public void displayDetails() {
        displayBrand();
        System.out.println("Payload Capacity: " + payload + " lbs");
    }
}

// Interface
interface Electric {
    void chargeBattery();
}

// ElectricCar Class
class ElectricCar extends Car implements Electric {
    private int battery;

    public ElectricCar(String brand, int doors, int battery) {
        super(brand, doors);
        this.battery = battery;
    }

    @Override
    public void displayDetails() {
        displayBrand();
        System.out.println("Number of Doors: " + doors);
        System.out.println("Battery Capacity: " + battery + " kWh");
    }

    @Override
    public void chargeBattery() {
        System.out.println("Charging the battery with capacity: " + battery + " kWh.");
    }
}

// Main Method
public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota", 4);
        System.out.println("=== Car Details ===");
        car.displayDetails();

        Truck truck = new Truck("Ford", 2000);
        System.out.println("\n=== Truck Details ===");
        truck.displayDetails();

        ElectricCar ecar = new ElectricCar("Tesla", 4, 100);
        System.out.println("\n=== Electric Car Details ===");
        ecar.displayDetails();
        ecar.chargeBattery();

        System.out.println("\n=== Polymorphism Demo ===");
        Vehicle v = ecar;
        v.displayBrand();
    }
}
