package org.example;
import java.util.Scanner;
public class Q9 {

    class StudentGrade2D {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            // Input number of students
            System.out.print("Enter number of students: ");
            int n = input.nextInt();

            if (n <= 0) {
                System.err.println("Invalid input.");
                System.exit(0);
            }

            // 2D Array: [student][subject]
            double[][] marks = new double[n][3];

            double[] percentage = new double[n];
            char[] grade = new char[n];

            // Input marks
            for (int i = 0; i < n; i++) {

                System.out.println("\nStudent " + (i + 1));

                for (int j = 0; j < marks[i].length; j++) {

                    if (j == 0)
                        System.out.print("Enter Physics: ");
                    else if (j == 1)
                        System.out.print("Enter Chemistry: ");
                    else
                        System.out.print("Enter Maths: ");

                    marks[i][j] = input.nextDouble();

                    // Validate
                    if (marks[i][j] < 0) {
                        System.err.println("Invalid marks. Re-enter.");
                        j--;
                    }
                }

                // Calculate percentage
                percentage[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3;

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

            // Display results
            System.out.println("\n--- Results ---");

            for (int i = 0; i < n; i++) {
                System.out.println("Student " + (i + 1) +
                        " | Percentage: " + percentage[i] +
                        " | Grade: " + grade[i]);
            }

            input.close();
        }
    }
}
