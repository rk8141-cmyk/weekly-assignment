package org.example;

import java.util.Scanner;

public class Q10 {

    class HeightConvert {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter height in cm: ");
            double cm = input.nextDouble();

            double inches = cm / 2.54;
            int feet = (int)(inches / 12);
            double remainingInches = inches % 12;

            System.out.println("Height = " + feet + " feet " + remainingInches + " inches");

            input.close();
        }
    }
}
