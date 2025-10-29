import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bill bill = new Bill();
        char choice = 0;

        System.out.println("=== Cloth Shopping Billing System ===");

        do {
            System.out.print("Enter item price: ₹");
            double price = scanner.nextDouble();

            if (price <= 0) {
                System.out.println("Invalid price. Try again.");
                continue;
            }

            bill.addItem(price);

            System.out.print("Do you want to add another item? (Y/N): ");
            choice = scanner.next().charAt(0);

        } while (choice == 'Y' || choice == 'y');

        bill.printBill();
        scanner.close();
    }
}

