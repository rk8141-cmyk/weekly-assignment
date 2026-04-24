package org.example;
import java.util.Scanner;
public class Q2 {

    class NumberAnalysis {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            // Array of 5 numbers
            int[] numbers = new int[5];

            // Input values
            for (int i = 0; i < numbers.length; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                numbers[i] = input.nextInt();
            }

            // Analyze numbers
            for (int i = 0; i < numbers.length; i++) {

                if (numbers[i] > 0) {
                    if (numbers[i] % 2 == 0) {
                        System.out.println(numbers[i] + " is Positive Even");
                    } else {
                        System.out.println(numbers[i] + " is Positive Odd");
                    }
                } else if (numbers[i] < 0) {
                    System.out.println(numbers[i] + " is Negative");
                } else {
                    System.out.println(numbers[i] + " is Zero");
                }
            }

            // Compare first and last element
            if (numbers[0] == numbers[numbers.length - 1]) {
                System.out.println("First and Last are Equal");
            } else if (numbers[0] > numbers[numbers.length - 1]) {
                System.out.println("First is Greater");
            } else {
                System.out.println("Last is Greater");
            }

            input.close();
        }
    }
}
