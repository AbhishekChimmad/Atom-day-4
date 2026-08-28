import java.util.Scanner;

class FoodItem {

    String itemName;
    int id;
    double price;
    int quantity;

    FoodItem(String itemName, int id, double price, int quantity) {
        this.itemName = itemName;
        this.id = id;
        this.price = price;
        this.quantity = quantity;
    }

    void displayDetails() {
        System.out.println("Item Name : " + itemName);
        System.out.println("Item ID   : " + id);
        System.out.println("Price     : " + price);
        System.out.println("Quantity  : " + quantity);
    }

    double calculateTotal() {
        return price * quantity;
    }

    double calculateDiscount() {
        double total = calculateTotal();

        if (total >= 500) {
            return total * 0.10;
        } else {
            return 0;
        }
    }

    void displayBill() {

        double total = calculateTotal();
        double discount = calculateDiscount();
        double finalBill = total - discount;

        displayDetails();

        System.out.println("Total      : " + total);
        System.out.println("Discount   : " + discount);
        System.out.println("Final Bill : " + finalBill);
    }


    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== FOOD ORDERING SYSTEM =====");

        System.out.println("1. Cheese Pizza - Rs.250");
        System.out.println("2. Veg Pizza - Rs.200");
        System.out.println("3. Cheese Burger - Rs.180");
        System.out.println("4. Veg Burger - Rs.150");
        System.out.println("5. Chicken Biryani - Rs.250");
        System.out.println("6. Veg Biryani - Rs.180");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        FoodItem item;

        switch (choice) {

            case 1:
                item = new FoodItem("Cheese Pizza", 101, 250, quantity);
                break;

            case 2:
                item = new FoodItem("Veg Pizza", 102, 200, quantity);
                break;

            case 3:
                item = new FoodItem("Cheese Burger", 201, 180, quantity);
                break;

            case 4:
                item = new FoodItem("Veg Burger", 202, 150, quantity);
                break;

            case 5:
                item = new FoodItem("Chicken Biryani", 301, 250, quantity);
                break;

            case 6:
                item = new FoodItem("Veg Biryani", 302, 180, quantity);
                break;

            default:
                System.out.println("Invalid choice");
                sc.close();
                return;
        }

        System.out.println("\n===== FINAL BILL =====");

        item.displayBill();

        sc.close();
    }
}