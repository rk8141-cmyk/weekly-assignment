package org.example;
import java.util.Scanner;
public class Q2 {

    class FriendsAnalysis {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            String[] names = {"Amar", "Akbar", "Anthony"};
            int[] ages = new int[3];
            double[] heights = new double[3];

            // Input
            for (int i = 0; i < names.length; i++) {

                System.out.print("Enter age of " + names[i] + ": ");
                ages[i] = input.nextInt();

                System.out.print("Enter height of " + names[i] + ": ");
                heights[i] = input.nextDouble();

                if (ages[i] < 0 || heights[i] <= 0) {
                    System.err.println("Invalid input.");
                    i--;
                }
            }

            // Find youngest & tallest
            int minAgeIndex = 0;
            int maxHeightIndex = 0;

            for (int i = 1; i < names.length; i++) {
                if (ages[i] < ages[minAgeIndex]) {
                    minAgeIndex = i;
                }
                if (heights[i] > heights[maxHeightIndex]) {
                    maxHeightIndex = i;
                }
            }

            System.out.println("Youngest: " + names[minAgeIndex]);
            System.out.println("Tallest: " + names[maxHeightIndex]);

            input.close();
        }
    }
}
