import complex.complex_number;

class Vehicle {
    private String brand;
    private String model;
    private int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    // Method to display vehicle information
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

// The Car class, extending Vehicle
class Car extends Vehicle {
    private int numDoors;

    // Constructor for Car
    public Car(String brand, String model, int year, int numDoors) {
        super(brand, model, year);
        this.numDoors = numDoors;
    }

    // Getter method for numDoors
    public int getNumDoors() {
        return numDoors;
    }

    // Method to display car information
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Doors: " + numDoors);
    }
}

// The Train class, extending Vehicle
class Train extends Vehicle {
    private int numCars;

    // Constructor for Train
    public Train(String brand, String model, int year, int numCars) {
        super(brand, model, year);
        this.numCars = numCars;
    }

    // Getter method for numCars
    public int getNumCars() {
        return numCars;
    }

    // Method to display train information
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Cars: " + numCars);
    }
}

// The Truck class, extending Vehicle
class Truck extends Vehicle {
    private double loadCapacity;

    // Constructor for Truck
    public Truck(String brand, String model, int year, double loadCapacity) {
        super(brand, model, year);
        this.loadCapacity = loadCapacity;
    }

    // Getter method for loadCapacity
    public double getLoadCapacity() {
        return loadCapacity;
    }

    // Method to display truck information
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Load Capacity: " + loadCapacity + " tons");
    }
}

public class pick {
    public static void main(String[] args) {
        complex_number c = new complex_number();
        System.out.println(c.a); // Access 'a' using an instance of complex_number
        Truck t = new Truck("EICHER", "TATA", 5, 20);
        System.out.println("Display information for truck ");
        t.displayInfo();
        Train t2 = new Train("nortia", "south africa", 7, 20);
        System.out.println("Display information for train ");
        t2.displayInfo();
        Car k = new Car("thar", "mahindra", 3, 4);
        System.out.println("Display information for car");
        k.displayInfo();
    }
}