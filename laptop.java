class Laptop {
String brand;
String model;
double ram;
double storage;

public void start() {
System.out.println("Laptop started");
}
public static void main(String[] args) {

Laptop l1 = new Laptop();
System.out.println("Brand: ");
l1.brand = "HP Victus";

System.out.println("Model: ");
l1.model = "Victus";

System.out.println("RAM: ");
l1.ram = 16;

System.out.println("Storage: ");
l1.storage = 512;

System.out.println("\nLaptop Details:");
System.out.println("Brand: " + l1.brand);
System.out.println("Model: " + l1.model);
System.out.println("RAM: " + l1.ram + " GB");
System.out.println("Storage: " + l1.storage + " GB");

        l1.start();
    }
}