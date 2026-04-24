package org.example;
import java.util.Scanner;
public class Q4 {

    class StoreNumbers {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            double[] numbers = new double[10];
            double total = 0.0;
            int index = 0;

            // Infinite loop
            while (true) {

                System.out.print("Enter number: ");
                double value = input.nextDouble();

                // Break condition
                if (value <= 0 || index == numbers.length) {
                    break;
                }

                numbers[index] = value;
                index++;
            }

            // Calculate sum
            for (int i = 0; i < index; i++) {
                total += numbers[i];
                System.out.println("Value: " + numbers[i]);
            }

            System.out.println("Total = " + total);

            input.close();
        }
    }
}
