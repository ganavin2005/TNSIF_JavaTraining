package org.tnsif.acc.c2tc.datatype_typecasting;

public class ShoppingCart {

    public static void main(String[] args) {

        // Implicit (smaller -> larger)

        int quantity = 3;
        double pricePerItem = 99.50d;

        double total_price = quantity * pricePerItem;

        double discount = 10.75;

        double finalPrice = total_price - discount;

        System.out.println("Quantity: " + quantity);
        System.out.println("Price per item: " + pricePerItem);
        System.out.println("Total price: " + total_price);
        System.out.println("Discount: " + discount);
        System.out.println("Final price: " + finalPrice);
    }
}