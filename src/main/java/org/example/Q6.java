package org.example;
import java.util.Scanner;
public class Q6 {

    class BMIProgram {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter number of persons: ");
            int n = input.nextInt();

            double[] weight = new double[n];
            double[] height = new double[n];
            double[] bmi = new double[n];
            String[] status = new String[n];

            // Input
            for (int i = 0; i < n; i++) {

                System.out.print("Enter weight: ");
                weight[i] = input.nextDouble();

                System.out.print("Enter height (m): ");
                height[i] = input.nextDouble();

                if (weight[i] <= 0 || height[i] <= 0) {
                    System.err.println("Invalid input.");
                    i--;
                }
            }

            // Calculate BMI
            for (int i = 0; i < n; i++) {

                bmi[i] = weight[i] / (height[i] * height[i]);

                if (bmi[i] < 18.5)
                    status[i] = "Underweight";
                else if (bmi[i] < 25)
                    status[i] = "Normal";
                else
                    status[i] = "Overweight";
            }

            // Output
            for (int i = 0; i < n; i++) {
                System.out.println("BMI: " + bmi[i] + " Status: " + status[i]);
            }

            input.close();
        }
    }
}
