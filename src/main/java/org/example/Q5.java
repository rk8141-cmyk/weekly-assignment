package org.example;
import java.util.Scanner;
public class Q5 {
    class ReverseNumber {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter number: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.err.println("Invalid number.");
                System.exit(0);
            }

            int temp = number;
            int count = 0;

            // Count digits
            while (temp > 0) {
                count++;
                temp /= 10;
            }

            int[] digits = new int[count];

            for (int i = 0; i < digits.length; i++) {
                digits[i] = number % 10;
                number /= 10;
            }

            System.out.print("Reversed: ");
            for (int i = 0; i < digits.length; i++) {
                System.out.print(digits[i]);
            }

            input.close();
        }
    }
}
