package org.example;
import java.util.Scanner;
public class Q9 {

    class DiscountInput {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter fee: ");
            double fee = input.nextDouble();

            System.out.print("Enter discount %: ");
            double discountPercent = input.nextDouble();

            double discount = fee * discountPercent / 100;
            double finalFee = fee - discount;

            System.out.println("Discount = " + discount +
                    "\nFinal Fee = " + finalFee);

            input.close();
        }
    }
}
