package org.example;
import java.util.Scanner;
public class Q2 {

    class TriangleArea {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            double base = input.nextDouble();
            double height = input.nextDouble();

            double areaCm = 0.5 * base * height;
            double areaIn = areaCm / (2.54 * 2.54);

            System.out.println("Area in cm^2 = " + areaCm);
            System.out.println("Area in inch^2 = " + areaIn);

            input.close();
        }
    }
}
