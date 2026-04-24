package org.example;
import java.util.Scanner;

public class Q6 {
    class QuotientRemainder {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            int num1 = input.nextInt();
            int num2 = input.nextInt();

            System.out.println("Quotient = " + (num1 / num2));
            System.out.println("Remainder = " + (num1 % num2));

            input.close();
        }
    }
}
