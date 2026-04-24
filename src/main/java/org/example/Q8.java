package org.example;
import java.util.Scanner;
public class Q8 {

    class DoubleOperations {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            double a = input.nextDouble();
            double b = input.nextDouble();
            double c = input.nextDouble();

            System.out.println(a + b * c);
            System.out.println(a * b + c);
            System.out.println(c + a / b);
            System.out.println(a % b + c);

            input.close();
        }
    }
}
