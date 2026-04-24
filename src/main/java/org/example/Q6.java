package org.example;
import java.util.Scanner;
public class Q6 {


    class MeanHeight {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            double[] heights = new double[11];
            double sum = 0;

            // Input heights
            for (int i = 0; i < heights.length; i++) {
                System.out.print("Enter height " + (i + 1) + ": ");
                heights[i] = input.nextDouble();

                if (heights[i] <= 0) {
                    System.err.println("Invalid height.");
                    System.exit(0);
                }

                sum += heights[i];
            }

            double mean = sum / heights.length;

            System.out.println("Mean height = " + mean);

            input.close();
        }
    }
}
