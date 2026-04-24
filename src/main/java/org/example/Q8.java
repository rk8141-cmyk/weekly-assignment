package org.example;
import java.util.Scanner;
public class Q8 {

    class FactorsProgram {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter number: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.err.println("Invalid number.");
                System.exit(0);
            }

            int maxSize = 10;
            int[] factors = new int[maxSize];
            int index = 0;

            for (int i = 1; i <= number; i++) {

                if (number % i == 0) {

                    // Resize array if needed
                    if (index == maxSize) {
                        maxSize *= 2;
                        int[] temp = new int[maxSize];

                        for (int j = 0; j < factors.length; j++) {
                            temp[j] = factors[j];
                        }

                        factors = temp;
                    }

                    factors[index++] = i;
                }
            }

            System.out.println("Factors:");
            for (int i = 0; i < index; i++) {
                System.out.print(factors[i] + " ");
            }

            input.close();
        }
    }
}
