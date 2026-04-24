package org.example;
import java.util.Scanner;
public class Q3 {

    class SquareSide {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            double perimeter = input.nextDouble();
            double side = perimeter / 4;

            System.out.println("Side = " + side);

            input.close();
        }
    }
}
