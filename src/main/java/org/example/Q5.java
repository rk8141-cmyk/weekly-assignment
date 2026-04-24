package org.example;
import java.util.Scanner;
public class Q5 {
    class TotalPrice {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            double price = input.nextDouble();
            int quantity = input.nextInt();

            double total = price * quantity;

            System.out.println("Total Price = " + total);

            input.close();
        }
    }
}
