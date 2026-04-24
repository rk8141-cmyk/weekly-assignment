package org.example;
import java.util.Scanner;
public class Q4 {

    class DynamicDigits {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter number: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.err.println("Invalid number.");
                System.exit(0);
            }

            int maxDigit = 10;
            int[] digits = new int[maxDigit];
            int index = 0;

            while (number != 0) {

                if (index == maxDigit) {

                    maxDigit += 10;
                    int[] temp = new int[maxDigit];

                    for (int i = 0; i < digits.length; i++) {
                        temp[i] = digits[i];
                    }

                    digits = temp;
                }

                digits[index++] = number % 10;
                number /= 10;
            }

            System.out.println("Digits stored successfully.");

            input.close();
        }
    }
}
