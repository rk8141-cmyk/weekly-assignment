package org.example;

import java.util.Scanner;

public class Q9 {

    class TwoDToOneD {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter rows: ");
            int rows = input.nextInt();

            System.out.print("Enter columns: ");
            int cols = input.nextInt();

            if (rows <= 0 || cols <= 0) {
                System.err.println("Invalid size.");
                System.exit(0);
            }

            int[][] matrix = new int[rows][cols];

            // Input
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    matrix[i][j] = input.nextInt();
                }
            }

            int[] array = new int[rows * cols];
            int index = 0;

            // Copy
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    array[index++] = matrix[i][j];
                }
            }

            System.out.println("1D Array:");
            for (int i = 0; i < array.length; i++) {
                System.out.print(array[i] + " ");
            }

            input.close();
        }
    }
}
