package service;

import model.*;
import util.XMLUtils;

import java.util.*;

public class BillingSystem {
    private Map<String, MenuItem> menu;
    private final Scanner scanner = new Scanner(System.in);
    private final String menuFile = "menu.xml";
    private double discountPercent = 10.0;

    public BillingSystem() {
        this.menu = XMLUtils.loadMenu(menuFile);
    }

    public void ownerMenu() {
        while (true) {
            System.out.println("\n--- Owner Menu ---");
            System.out.println("1. Add Item\n2. Edit Item\n3. Delete Item\n4. Set Discount\n5. Back");
            int ch = scanner.nextInt();
            scanner.nextLine();

            switch (ch) {
                case 1 -> addItem();
                case 2 -> editItem();
                case 3 -> deleteItem();
                case 4 -> setDiscount();
                case 5 -> { XMLUtils.saveMenu(menuFile, menu); return; }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void addItem() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();
        System.out.print("Enter price: ");
        int price = scanner.nextInt();
        scanner.nextLine();

        menu.put(name.toLowerCase(), new MenuItem(name, price));
        System.out.println("Item added.");
    }

    private void editItem() {
        System.out.print("Enter item name to edit: ");
        String name = scanner.nextLine().toLowerCase();
        if (menu.containsKey(name)) {
            System.out.print("Enter new price: ");
            int newPrice = scanner.nextInt();
            menu.get(name).setPrice(newPrice);
            System.out.println("Price updated.");
        } else {
            System.out.println("Item not found.");
        }
    }

    private void deleteItem() {
        System.out.print("Enter item name to delete: ");
        String name = scanner.nextLine().toLowerCase();
        if (menu.remove(name) != null) {
            System.out.println("Item deleted.");
        } else {
            System.out.println("Item not found.");
        }
    }

    private void setDiscount() {
        System.out.print("Enter new discount %: ");
        discountPercent = scanner.nextDouble();
        System.out.println("Discount updated.");
    }

    public void showMenu() {
        System.out.println("\n--- Menu ---");
        int i = 1;
        for (MenuItem item : menu.values()) {
            System.out.println(i++ + ". " + item);
        }
    }

    public void takeOrder() {
        Order order = new Order();
        while (true) {
            showMenu();
            System.out.print("Enter item name to order (or 'done'): ");
            String name = scanner.nextLine().toLowerCase();
            if (name.equals("done")) break;

            if (menu.containsKey(name)) {
                System.out.print("Enter quantity: ");
                int qty = scanner.nextInt(); scanner.nextLine();
                order.addItem(new OrderItem(menu.get(name), qty));
            } else {
                System.out.println("Item not found.");
            }
        }

        printBill(order);
        XMLUtils.saveOrder("orderHistory.xml", order, discountPercent);
    }

    private void printBill(Order order) {
        System.out.println("\n--- Bill ---");
        for (OrderItem item : order.getItems()) {
            System.out.println(item.getItem().getName() + " x " + item.getQuantity() + " = ₹" + item.getTotalPrice());
        }

        int total = order.getTotal();
        System.out.println("Total = ₹" + total);
        if (total >= 500) {
            double discount = total * discountPercent / 100;
            System.out.println("Discount = ₹" + discount);
            System.out.println("Final Total = ₹" + (total - discount));
        } else {
            System.out.println("Final Total = ₹" + total);
        }
    }
}
