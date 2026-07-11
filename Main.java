package org.example;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("Alex", "alex@mail.com");
        Customer c2 = new Customer("Alex", "alex@mail.com");

        Item p1 = new Electronics("Smartphone", 799.99, 24);
        Item p2 = new Electronics("Laptop", 1200.00, 12);
        Item p3 = new Clothing("T-Shirt", 25.50, "L");

        System.out.println("Check equals: " + c1.equals(c2));
        System.out.println();

        Order order = new Order(c1);
        order.addItem(p2);
        order.addItem(p3);
        order.addItem(p1);

        System.out.println("--- All ---");
        order.getItems().forEach(System.out.println);

        System.out.println("\n--- Sorted ---");
        order.sortByPrice().forEach(System.out.println);

        System.out.println("\n--- Filtered ---");
        order.filterByCategory("Clothing").forEach(System.out.println);

        System.out.println("\n--- Search ---");
        System.out.println(order.searchByName("Laptop"));
    }
}