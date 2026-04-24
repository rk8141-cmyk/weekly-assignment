package org.example;
import java.util.Scanner;

public class Q8 {
    class StudentGrade {

        public static void main(String[] args) {

            // Create Scanner object
            Scanner input = new Scanner(System.in);

            // Take number of students
            System.out.print("Enter number of students: ");
            int n = input.nextInt();

            // Validate input
            if (n <= 0) {
                System.err.println("Invalid number of students.");
                System.exit(0);
            }

            // Arrays to store marks, percentage, grade
            double[] physics = new double[n];
            double[] chemistry = new double[n];
            double[] maths = new double[n];
            double[] percentage = new double[n];
            char[] grade = new char[n];

            // Input marks
            for (int i = 0; i < n; i++) {

                System.out.println("\nStudent " + (i + 1));

                System.out.print("Enter Physics marks: ");
                physics[i] = input.nextDouble();

                System.out.print("Enter Chemistry marks: ");
                chemistry[i] = input.nextDouble();

                System.out.print("Enter Maths marks: ");
                maths[i] = input.nextDouble();

                // Validate marks
                if (physics[i] < 0 || chemistry[i] < 0 || maths[i] < 0) {
                    System.err.println("Invalid marks. Re-enter.");
                    i--;
                    continue;
                }

                // Calculate percentage
                percentage[i] = (physics[i] + chemistry[i] + maths[i]) / 3;

                // Assign grade
                if (percentage[i] >= 80)
                    grade[i] = 'A';
                else if (percentage[i] >= 70)
                    grade[i] = 'B';
                else if (percentage[i] >= 60)
                    grade[i] = 'C';
                else if (percentage[i] >= 50)
                    grade[i] = 'D';
                else if (percentage[i] >= 40)
                    grade[i] = 'E';
                else
                    grade[i] = 'R';
            }

            // Display result
            System.out.println("\n--- Student Results ---");

            for (int i = 0; i < n; i++) {
                System.out.println("Student " + (i + 1) +
                        " | Percentage: " + percentage[i] +
                        " | Grade: " + grade[i]);
            }

            input.close();
        }
    }
}
