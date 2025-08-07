import service.BillingSystem;
import java.util.Scanner;

public class HotelBillingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BillingSystem system = new BillingSystem();

        while (true) {
            System.out.println("\n1. Owner\n2. Customer\n3. Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> system.ownerMenu();
                case 2 -> system.takeOrder();
                case 3 -> {
                    System.out.println("Thanks!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
