package org.example;

import java.util.Scanner;

public class Q8 {

    class KmInput {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter km: ");
            double km = input.nextDouble();

            double miles = km / 1.6;

            System.out.println("Miles = " + miles);
            input.close();
        }
    }
}
