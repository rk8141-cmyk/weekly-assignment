package org.example;
import java.util.Scanner;
public class Q1 {
    class VotingEligibility {

        public static void main(String[] args) {

            // Create Scanner object
            Scanner input = new Scanner(System.in);

            // Declare array to store ages of 10 students
            int[] ages = new int[10];

            // Take input for ages
            for (int i = 0; i < ages.length; i++) {
                System.out.print("Enter age of student " + (i + 1) + ": ");
                ages[i] = input.nextInt();

                // Validate input
                if (ages[i] < 0) {
                    System.err.println("Invalid age entered. Exiting...");
                    System.exit(0);
                }
            }

            // Check voting eligibility
            for (int i = 0; i < ages.length; i++) {
                if (ages[i] >= 18) {
                    System.out.println("Student age " + ages[i] + " can vote.");
                } else {
                    System.out.println("Student age " + ages[i] + " cannot vote.");
                }
            }

            input.close();
        }
    }
}
