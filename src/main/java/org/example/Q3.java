package org.example;
import java.util.Scanner;
public class Q3 {

    class MultiplicationTable {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            // Input number
            System.out.print("Enter number: ");
            int number = input.nextInt();

            if (number <= 0) {
                System.err.println("Invalid number.");
                System.exit(0);
            }

            // Array to store results
            int[] table = new int[10];

            // Calculate table
            for (int i = 0; i < table.length; i++) {
                table[i] = number * (i + 1);
            }

            // Display table
            for (int i = 0; i < table.length; i++) {
                System.out.println(number + " * " + (i + 1) + " = " + table[i]);
            }

            input.close();
        }
    }
}
