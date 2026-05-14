package com.basics;
import java.util.*;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Order {
    String productName;
    int quantity;

    Order(String productName, int quantity) {
        this.productName = productName;
        this.quantity = quantity;
    }
}

public class Ecommerce {

    private static void generateInvoice(Order order) {

        double unitPrice = 0;

        if (order.productName.equalsIgnoreCase("Smartphone")) {
            unitPrice = 25000;
        } else if (order.productName.equalsIgnoreCase("Headphones")) {
            unitPrice = 15000;
        } else if (order.productName.equalsIgnoreCase("Laptop")) {
            unitPrice = 80000;
        } else if (order.productName.equalsIgnoreCase("Desktop")) {
            unitPrice = 50000;
        } else {
            System.out.println("Sorry, product not found.");
            return;
        }

        double subTotal = unitPrice * order.quantity;
        double discountRate = 0.0;

        if (subTotal > 50000) {
            discountRate = 0.10;
        }

        double discountAmount = subTotal * discountRate;
        double totalBill = subTotal - discountAmount;

        System.out.println("\n--- Invoice ---");
        System.out.println("Product: " + order.productName);
        System.out.println("Quantity: " + order.quantity);
        System.out.printf("Unit Price: %.2f\n", unitPrice);
        System.out.printf("Sub Total: %.2f\n", subTotal);
        System.out.printf("Discount (%.0f%%): %.2f\n", discountRate * 100, discountAmount);
        System.out.println("---------------------");
        System.out.printf("Total Bill: %.2f\n", totalBill);
        System.out.println("---------------------");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("---Welcome to Ecommerce---");

        System.out.println("Available Products:");
        System.out.println("- Smartphone [25000/-]");
        System.out.println("- Headphones [15000/-]");
        System.out.println("- Laptop [80000/-]");
        System.out.println("- Desktop [50000/-]");

        System.out.println("\nEnter product name you want to purchase:");
        String name = sc.next();

        System.out.println("Enter quantity of the product:");
        int quantity = sc.nextInt();

        Order userOrder = new Order(name, quantity);

        generateInvoice(userOrder);

        sc.close();
    }
}