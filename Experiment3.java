
// PROBLEM 1

// class Person {
// private int id;
// private String name;
// private String dateofbirth;
// private int age;
// private String street;
// private String city;
// private String pin;

// Person() {
// // default constuctor
// }

// Person(int id, String name, String dateofbirth, int age, String street,
// String city, String pin) {
// this.id = id;
// this.name = name;
// this.dateofbirth = dateofbirth;
// this.age = age;
// this.street = street;
// this.city = city;
// this.pin = pin;
// }
// public int getId() {
// return id;
// }
// public void setId(int id) {
// this.id = id;
// }
// public String getName() {
// return name;
// }
// public void setName(String name) {
// this.name = name;
// }
// public String getdateofbirth() {
// return dateofbirth;
// }
// public void setdateofbirth(String dateofbirth) {
// this.dateofbirth = dateofbirth;
// }
// public int getAge() {
// return age;
// }

// public void setAge(int age) {
// this.age = age;
// }

// public String getStreet() {
// return street;
// }

// public void setStreet(String street) {
// this.street = street;
// }

// public String getCity() {
// return city;
// }

// public void setCity(String city) {
// this.city = city;
// }

// public String getPin() {
// return pin;
// }

// public void setPin(String pin) {
// this.pin = pin;
// }
// }

// public class Experiment3 {
// public static void main(String[] args) {
// Person p = new Person();
// Person p2 = new Person(12, "WILLIAMSON", "29/06/1991", 34, "NEWZWALAND",
// "MELBOURN", "420010987");
// System.out.println("ID :" + p2.getId());
// System.out.println("NAME :" + p2.getName());
// System.out.println("DATEOFBIRTH : " + p2.getdateofbirth());
// System.out.println("age :" + p2.getAge());
// System.out.println("street :" + p2.getStreet());
// System.out.println("city :" + p2.getCity());
// System.out.println("pin : " + p2.getPin());

// }
// }

// PROBLEM 2 :

// class Department {

// private int id;
// private String name;
// private String dateOfEstablishment;
// private String headOfficeLocation;
// private int headId;
// private int numberOfEmployees;

// Department() {

// }

// Department(int id, String name, String dateOfEstablishment, String
// headOfficeLocation, int headId,
// int numberOfEmployees) {
// this.id = id;
// this.name = name;
// this.dateOfEstablishment = dateOfEstablishment;
// this.headOfficeLocation = headOfficeLocation;
// this.headId = headId;
// this.numberOfEmployees = numberOfEmployees;
// }

// void setID(int id) {
// this.id = id;
// }
// void setName(String name) {
// this.name = name;
// }
// void setDateOfEstablishment(String dateOfEstablishment) {
// this.dateOfEstablishment = dateOfEstablishment;
// }
// void setHeadOfficeLocation(String headOfficeLocation) {
// this.headOfficeLocation = headOfficeLocation;
// }
// void setHeadID(int headId) {
// this.headId = headId;
// }
// void setNumberOfEmployees(int numberOfEmployees) {
// this.numberOfEmployees = numberOfEmployees;
// }

// int getID() {
// return id;
// }
// String getName() {
// return name;
// }
// String getDateOfEstablishment() {
// return dateOfEstablishment;
// }
// String getHeadOfficeLocation() {
// return headOfficeLocation;
// }
// int getHeadID() {
// return headId;
// }
// int getNumberOfEmployees() {
// return numberOfEmployees;
// }
// }

// public class Experiment3 {
// public static void main(String[] args) {
// Department d = new Department(45, "joss buttler ", "13/2/1992", "nashik", 63,
// 1000);
// System.out.println("id : " + d.getID());
// System.out.println("name : " + d.getName());
// System.out.println("date of establishment : " + d.getDateOfEstablishment());
// System.out.println("head office location : " + d.getHeadOfficeLocation());
// System.out.println("head id : " + d.getHeadID());
// System.out.println("number of employees : " + d.getNumberOfEmployees());
// }
// }

// PROBLEM 3

// class Point {
//     private double x;
//     private double y;
//     private double z;

//     Point() {

//     }

//     Point(double x, double y, double z) {
//         this.x = x;
//         this.y = y;
//         this.z = z;
//     }

//     void setX(double x) {
//         this.x = x;
//     }

//     void setY(double y) {
//         this.y = y;
//     }

//     void setZ(double z) {
//         this.z = z;
//     }

//     double getX() {
//         return x;
//     }

//     double getY() {
//         return y;
//     }

//     double getZ() {
//         return z;
//     }
// }

// public class Experiment3 {
//     public static void main(String[] args) {
//         Point p = new Point(12.45, 89.87, 34.34);
//         System.out.println("X :" + p.getX());
//         System.out.println("Y :" + p.getY());
//         System.out.println("Z :" + p.getZ());
//     }
// }

// PROBLEM 4

// class Vehicle {
//     private String registrationNumber;
//     private String rcBookNumber;
//     private String manufacturer;
//     private int numberOfWheels;
//     private String vehicleType;
//     private String model;
//     private int numberOfSeats;

//     Vehicle() {

//     }

//     Vehicle(String registrationNumber, String rcBookNumber, String manufacturer,
//             int numberOfWheels, String vehicleType, String model, int numberOfSeats) {
//         this.registrationNumber = registrationNumber;
//         this.rcBookNumber = rcBookNumber;
//         this.manufacturer = manufacturer;
//         this.numberOfWheels = numberOfWheels;
//         this.vehicleType = vehicleType;
//         this.model = model;
//         this.numberOfSeats = numberOfSeats;
//     }

//     void setRegistrationNumber(String registrationNumber) {
//         this.registrationNumber = registrationNumber;
//     }

//     void setRCBookNumber(String rcBookNumber) {
//         this.rcBookNumber = rcBookNumber;
//     }

//     void setManufacturer(String manufacturer) {
//         this.manufacturer = manufacturer;
//     }

//     void setNumberOfWheels(int numberOfWheels) {
//         this.numberOfWheels = numberOfWheels;
//     }

//     void setVehicleType(String vehicleType) {
//         this.vehicleType = vehicleType;
//     }

//     void setModel(String model) {
//         this.model = model;
//     }

//     void setNumberOfSeats(int numberOfSeats) {
//         this.numberOfSeats = numberOfSeats;
//     }

//     String getRegistrationNumber() {
//         return registrationNumber;
//     }

//     String getRCBookNumber() {
//         return rcBookNumber;
//     }

//     String getManufacturer() {
//         return manufacturer;
//     }

//     int getNumberOfWheels() {
//         return numberOfWheels;
//     }

//     String getVehicleType() {
//         return vehicleType;
//     }

//     String getModel() {
//         return model;
//     }

//     int getNumberOfSeats() {
//         return numberOfSeats;
//     }
// }

// public class Experiment3 {
//     public static void main(String[] args) {
//         Vehicle v = new Vehicle("THAR2345", "FORTUNER8796", "mahindra", 4,
//                 "LIKE_HITMAN_SHARMA", "LIKE_BOOM_BOOM_BUMRAH", 4);
//         System.out.println("registration number :" + v.getRegistrationNumber());
//         System.out.println("rc book number :" + v.getRCBookNumber());
//         System.out.println("manufacturer :" + v.getManufacturer());
//         System.out.println("number of wheels :" + v.getNumberOfWheels());
//         System.out.println("vehicle type :" + v.getVehicleType());
//         System.out.println("model :" + v.getModel());
//         System.out.println("number of seats :" + v.getNumberOfSeats());

//     }
// }

// PROBLEM 5

// import java.util.ArrayList;
// import java.util.List;
// class Laptop {
// private String imeiNumber;
// private String processorName;
// private double processorSpeed;
// private String primaryMemoryType;
// private int primaryMemoryCapacity;
// private String secondaryStorageType;
// private int secondaryStorageCapacity;
// private String screenResolution;
// private String screenType;
// private boolean isLED;
// private List<String> listOfPorts;
// private String osInstalled;

// Laptop() {

// }

// Laptop(String imeiNumber, String processorName, double processorSpeed, String
// primaryMemoryType,
// int primaryMemoryCapacity, String secondaryStorageType, int
// secondaryStorageCapacity,
// String screenResolution, String screenType, boolean isLED, List<String>
// listOfPorts, String osInstalled) {
// this.imeiNumber = imeiNumber;
// this.processorName = processorName;
// this.processorSpeed = processorSpeed;
// this.primaryMemoryType = primaryMemoryType;
// this.primaryMemoryCapacity = primaryMemoryCapacity;
// this.secondaryStorageType = secondaryStorageType;
// this.secondaryStorageCapacity = secondaryStorageCapacity;
// this.screenResolution = screenResolution;
// this.screenType = screenType;
// this.isLED = isLED;
// this.listOfPorts = listOfPorts;
// this.osInstalled = osInstalled;
// }

// void setIMEINumber(String imeiNumber) {
// this.imeiNumber = imeiNumber;
// }
// void setProcessorName(String processorName) {
// this.processorName = processorName;
// }
// void setProcessorSpeed(double processorSpeed) {
// this.processorSpeed = processorSpeed;
// }
// void setPrimaryMemoryType(String primaryMemoryType) {
// this.primaryMemoryType = primaryMemoryType;
// }
// void setPrimaryMemoryCapacity(int primaryMemoryCapacity) {
// this.primaryMemoryCapacity = primaryMemoryCapacity;
// }
// void setSecondaryStorageType(String secondaryStorageType) {
// this.secondaryStorageType = secondaryStorageType;
// }
// void setSecondaryStorageCapacity(int secondaryStorageCapacity) {
// this.secondaryStorageCapacity = secondaryStorageCapacity;
// }
// void setScreenResolution(String screenResolution) {
// this.screenResolution = screenResolution;
// }
// void setScreenType(String screenType) {
// this.screenType = screenType;
// }
// void setIsLED(boolean isLED) {
// this.isLED = isLED;
// }
// void setListOfPorts(List<String> listOfPorts) {
// this.listOfPorts = listOfPorts;
// }
// void setOSInstalled(String osInstalled) {
// this.osInstalled = osInstalled;
// }
// String getIMEINumber() {
// return imeiNumber;
// }
// String getProcessorName() {
// return processorName;
// }
// double getProcessorSpeed() {
// return processorSpeed;
// }
// String getPrimaryMemoryType() {
// return primaryMemoryType;
// }
// int getPrimaryMemoryCapacity() {
// return primaryMemoryCapacity;
// }
// String getSecondaryStorageType() {
// return secondaryStorageType;
// }
// int getSecondaryStorageCapacity() {
// return secondaryStorageCapacity;
// }
// String getScreenResolution() {
// return screenResolution;
// }
// String getScreenType() {
// return screenType;
// }
// boolean getIsLED() {
// return isLED;
// }
// List<String> getListOfPorts() {
// return listOfPorts;
// }
// String getOSInstalled() {
// return osInstalled;
// }
// }

// public class Experiment3 {
// public static void main(String[] args) {
// List<String> namesList = new ArrayList();
// namesList.add("yash");
// namesList.add("dhawan");

// Laptop l = new Laptop("7822 steve smith", "i 7", 20000, "jonny bairstow",
// 12000, "ben stokes", 18000,
// "david malan", "rassi van dur dussen", true, namesList, "ben stokes");
// System.out.println("imei numner :" + l.getIMEINumber());
// System.out.println("processor name :" + l.getProcessorName());
// System.out.println("processor speed :" + l.getProcessorSpeed());
// System.out.println("primary memory type :" + l.getPrimaryMemoryType());
// System.out.println("primary memory capacity :" + l.getPrimaryMemoryType());
// System.out.println("secondary storage type :" + l.getSecondaryStorageType());
// System.out.println("secondary storage capacity :" +
// l.getSecondaryStorageCapacity());
// System.out.println("screen resolution :" + l.getScreenResolution());
// System.out.println("screen type :" + l.getScreenType());
// System.out.println("is led :" + l.getIsLED());
// System.out.println("list of ports :" + l.getListOfPorts());
// System.out.println("os installed :" + l.getOSInstalled());
// }
// }

// PROBLEM 6

// interface Taxable {
// public int cost();

// public int percentgst();
// }

// class item implements Taxable {

// public int price;
// public int gst;

// public item(int price, int gst) {
// this.price = price;
// this.gst = gst;
// }

// public int cost() {
// return price;
// }

// public int percentgst() {
// return gst;
// }
// }

// public class Experiment3 {
// public static void main(String[] args) {
// item i = new item(23, 3);
// System.out.println("the price of item is :" + i.cost());
// System.out.println("the gst percentage of item is :" + i.percentgst());
// }
// }

// PROBLEM 3.3

class Vehicle {
    private String brand;
    private String model;
    private int year;

    // Constructor for Vehicle
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Getter methods for Vehicle attributes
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

public class Experiment3 {
    public static void main(String[] args) {

        Truck t = new Truck("EICHER", "TATA", 5, 20);
        System.out.println("Display information for truck ");
        t.displayInfo();
        Train t2 = new Train("nortia", "south africa", 7, 20);
        System.out.println("Display information for train ");
        t2.displayInfo();
        Car c = new Car("thar", "mahindra", 3, 4);
        System.out.println("Display information for car");
        c.displayInfo();

    }
}

// Define classes Car, Train and Truck with necessary
// member fields, constructors and methods. Make them
// extend class Vehicle.

// PROBLEM 3.4

// class Gadget {
// private String model;
// private double price;
// public Gadget(String model, double price) {
// this.model = model;
// this.price = price;
// }
// public String getModel() {
// return model;
// }
// public double getPrice() {
// return price;
// }
// public void displayInfo() {
// System.out.println("Model: " + model);
// System.out.println("Price: " + price + " lakh");
// }
// }
// class Laptop extends Gadget {
// private String processor;
// private int storageSize;
// public Laptop(String model, double price, String processor, int storageSize)
// {
// super(model, price);
// this.processor = processor;
// this.storageSize = storageSize;
// }
// public String getProcessor() {
// return processor;
// }
// public int getStorageSize() {
// return storageSize;
// }

// public void displayInfo() {
// super.displayInfo();
// System.out.println("Processor: " + processor);
// System.out.println("Storage Size: " + storageSize + " GB");
// }
// }
// public class Experiment3 {
// public static void main(String[] args) {
// Laptop l = new Laptop("Lenovo", 110000, "i7", 156);
// l.displayInfo();
// }
// }

// Experiment no 3.5

// class Vehicle {
// private String brand;
// private String model;
// private int year;

// // Constructor for Vehicle
// public Vehicle(String brand, String model, int year) {
// this.brand = brand;
// this.model = model;
// this.year = year;
// }
// // Getter methods for Vehicle attributes
// public String getBrand() {
// return brand;
// }
// public String getModel() {
// return model;
// }
// public int getYear() {
// return year;
// }
// // Method to display vehicle information
// public void displayInfo() {
// System.out.println("Brand: " + brand);
// System.out.println("Model: " + model);
// System.out.println("Year: " + year);
// }
// }

// // The Car class, extending Vehicle
// class Car extends Vehicle {
// private int numDoors;
// // Constructor for Car
// public Car(String brand, String model, int year, int numDoors) {
// super(brand, model, year);
// this.numDoors = numDoors;
// }
// // Getter method for numDoors
// public int getNumDoors() {
// return numDoors;
// }
// // Method to display car information
// @Override
// public void displayInfo() {
// super.displayInfo();
// System.out.println("Number of Doors: " + numDoors);
// }
// }

// // The Train class, extending Vehicle
// class Train extends Vehicle {
// private int numCars;
// // Constructor for Train
// public Train(String brand, String model, int year, int numCars) {
// super(brand, model, year);
// this.numCars = numCars;
// }
// // Getter method for numCars
// public int getNumCars() {
// return numCars;
// }
// // Method to display train information
// @Override
// public void displayInfo() {
// super.displayInfo();
// System.out.println("Number of Cars: " + numCars);
// }
// }

// // The Truck class, extending Vehicle
// class Truck extends Vehicle {
// private double loadCapacity;
// // Constructor for Truck
// public Truck(String brand, String model, int year, double loadCapacity) {
// super(brand, model, year);
// this.loadCapacity = loadCapacity;
// }
// // Getter method for loadCapacity
// public double getLoadCapacity() {
// return loadCapacity;
// }
// // Method to display truck information
// @Override
// public void displayInfo() {
// super.displayInfo();
// System.out.println("Load Capacity: " + loadCapacity + " tons");
// }
// }

// public class Experiment3 {
// public static void main(String[] args) {

// Vehicle t = new Truck("EICHER", "TATA", 5, 20);
// System.out.println("Display information for truck ");
// t.displayInfo();
// Vehicle t2 = new Train("nortia", "south africa", 7, 20);
// System.out.println("Display information for train ");
// t2.displayInfo();
// Vehicle c = new Car("thar", "mahindra", 3, 4);
// System.out.println("Display information for car");
// c.displayInfo();

// }
// }

// Experirmnt no 3.6

// interface textable {
// public String getBrand();
// public String getModel();
// public int getYear();
// public void displayInfo();
// }

// class Vehicle implements textable {
// private String brand;
// private String model;
// private int year;

// // Constructor for Vehicle
// public Vehicle(String brand, String model, int year) {
// this.brand = brand;
// this.model = model;
// this.year = year;
// }

// // Getter methods for Vehicle attributes
// public String getBrand() {
// return brand;
// }

// public String getModel() {
// return model;
// }

// public int getYear() {
// return year;
// }

// // Method to display vehicle information
// public void displayInfo() {
// System.out.println("Brand: " + brand);
// System.out.println("Model: " + model);
// System.out.println("Year: " + year);
// }
// }

// // The Car class, extending Vehicle
// class Car extends Vehicle {
// private int numDoors;

// // Constructor for Car
// public Car(String brand, String model, int year, int numDoors) {
// super(brand, model, year);
// this.numDoors = numDoors;
// }

// // Getter method for numDoors
// public int getNumDoors() {
// return numDoors;
// }

// // Method to display car information
// @Override
// public void displayInfo() {
// super.displayInfo();
// System.out.println("Number of Doors: " + numDoors);
// }
// }

// // The Train class, extending Vehicle
// class Train extends Vehicle {
// private int numCars;

// // Constructor for Train
// public Train(String brand, String model, int year, int numCars) {
// super(brand, model, year);
// this.numCars = numCars;
// }

// // Getter method for numCars
// public int getNumCars() {
// return numCars;
// }

// // Method to display train information
// @Override
// public void displayInfo() {
// super.displayInfo();
// System.out.println("Number of Cars: " + numCars);
// }
// }

// // The Truck class, extending Vehicle
// class Truck extends Vehicle {
// private double loadCapacity;

// // Constructor for Truck
// public Truck(String brand, String model, int year, double loadCapacity) {
// super(brand, model, year);
// this.loadCapacity = loadCapacity;
// }

// // Getter method for loadCapacity
// public double getLoadCapacity() {
// return loadCapacity;
// }

// // Method to display truck information
// @Override
// public void displayInfo() {
// super.displayInfo();
// System.out.println("Load Capacity: " + loadCapacity + " tons");
// }
// }

// public class Experiment3 {
// public static void main(String[] args) {

// Vehicle t = new Truck("EICHER", "TATA", 5, 20);
// System.out.println("Display information for truck ");
// t.displayInfo();
// Vehicle t2 = new Train("nortia", "south africa", 7, 20);
// System.out.println("Display information for train ");
// t2.displayInfo();
// Vehicle c = new Car("thar", "mahindra", 3, 4);
// System.out.println("Display information for car");
// c.displayInfo();

// }
// }

// B)

// interface textable {
// public String getModel();
// public double getPrice();
// public void displayInfo();
// }

// class Gadget implements textable {
// private String model;
// private double price;

// public Gadget(String model, double price) {
// this.model = model;
// this.price = price;
// }

// public String getModel() {
// return model;
// }

// public double getPrice() {
// return price;
// }

// public void displayInfo() {
// System.out.println("Model: " + model);
// System.out.println("Price: " + price + " lakh");
// }
// }

// class Laptop extends Gadget {
// private String processor;
// private int storageSize;

// public Laptop(String model, double price, String processor, int storageSize)
// {
// super(model, price);
// this.processor = processor;
// this.storageSize = storageSize;
// }

// public String getProcessor() {
// return processor;
// }

// public int getStorageSize() {
// return storageSize;
// }

// public void displayInfo() {
// super.displayInfo();
// System.out.println("Processor: " + processor);
// System.out.println("Storage Size: " + storageSize + " GB");
// }
// }

// public class Experiment3 {
// public static void main(String[] args) {
// Laptop l = new Laptop("Lenovo", 110000, "i7", 156);
// l.displayInfo();
// }
// }

// Experiment 3.7

// A)

// interface textable {
// public void displayInfo();
// public int getNumDoors();
// }

// class Vehicle {
// private String brand;
// private String model;
// private int year;

// // Constructor for Vehicle
// public Vehicle(String brand, String model, int year) {
// this.brand = brand;
// this.model = model;
// this.year = year;
// }

// // Getter methods for Vehicle attributes
// public String getBrand() {
// return brand;
// }

// public String getModel() {
// return model;
// }

// public int getYear() {
// return year;
// }

// // Method to display vehicle information
// public void displayInfo() {
// System.out.println("Brand: " + brand);
// System.out.println("Model: " + model);
// System.out.println("Year: " + year);
// }
// }

// class Car extends Vehicle implements textable {
// private int numDoors;

// public Car(String brand, String model, int year, int numDoors) {
// super(brand, model, year);
// this.numDoors = numDoors;
// }

// public int getNumDoors() {
// return numDoors;
// }

// @Override
// public void displayInfo() {
// super.displayInfo();
// System.out.println("Number of Doors: " + numDoors);
// }
// }

// // The Train class, extending Vehicle
// class Train extends Vehicle {
// private int numCars;

// // Constructor for Train
// public Train(String brand, String model, int year, int numCars) {
// super(brand, model, year);
// this.numCars = numCars;
// }

// // Getter method for numCars
// public int getNumCars() {
// return numCars;
// }

// // Method to display train information
// @Override
// public void displayInfo() {
// super.displayInfo();
// System.out.println("Number of Cars: " + numCars);
// }
// }

// // The Truck class, extending Vehicle
// class Truck extends Vehicle {
// private double loadCapacity;

// // Constructor for Truck
// public Truck(String brand, String model, int year, double loadCapacity) {
// super(brand, model, year);
// this.loadCapacity = loadCapacity;
// }

// // Getter method for loadCapacity
// public double getLoadCapacity() {
// return loadCapacity;
// }

// // Method to display truck information
// @Override
// public void displayInfo() {
// super.displayInfo();
// System.out.println("Load Capacity: " + loadCapacity + " tons");
// }
// }

// public class Experiment3 {
// public static void main(String[] args) {

// Vehicle t = new Truck("EICHER", "TATA", 5, 20);
// System.out.println("Display information for truck ");
// t.displayInfo();
// Vehicle t2 = new Train("nortia", "south africa", 7, 20);
// System.out.println("Display information for train ");
// t2.displayInfo();
// Vehicle c = new Car("thar", "mahindra", 3, 4);
// System.out.println("Display information for car");
// c.displayInfo();

// }
// }

// b)

// interface textable {
// public void displayInfo();
// public int getStorageSize();
// public String getProcessor();
// }

// class Gadget {
// private String model;
// private double price;

// public Gadget(String model, double price) {
// this.model = model;
// this.price = price;
// }

// public String getModel() {
// return model;
// }

// public double getPrice() {
// return price;
// }

// public void displayInfo() {
// System.out.println("Model: " + model);
// System.out.println("Price: " + price + " lakh");
// }
// }

// class Laptop extends Gadget implements textable {
// private String processor;
// private int storageSize;

// public Laptop(String model, double price, String processor, int storageSize)
// {
// super(model, price);
// this.processor = processor;
// this.storageSize = storageSize;
// }
// public String getProcessor() {
// return processor;
// }
// public int getStorageSize() {
// return storageSize;
// }
// public void displayInfo() {
// super.displayInfo();
// System.out.println("Processor: " + processor);
// System.out.println("Storage Size: " + storageSize + " GB");
// }
// }

// public class Experiment3 {
// public static void main(String[] args) {
// Laptop l = new Laptop("Lenovo", 110000, "i7", 156);
// l.displayInfo();
// }
// }

// Experiment 3.8
