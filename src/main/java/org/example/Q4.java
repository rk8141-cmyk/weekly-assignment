package org.example;
import java.util.Scanner;

public class Q4 {

    class DistanceConvert {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            double feet = input.nextDouble();

            double yards = feet / 3;
            double miles = yards / 1760;

            System.out.println("Yards = " + yards);
            System.out.println("Miles = " + miles);

            input.close();
        }
    }
}
