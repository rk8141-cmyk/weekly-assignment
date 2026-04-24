package org.example;
import java.util.Scanner;
public class Q7 {

    class IntOperations {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            int a = input.nextInt();
            int b = input.nextInt();
            int c = input.nextInt();

            System.out.println(a + b * c);
            System.out.println(a * b + c);
            System.out.println(c + a / b);
            System.out.println(a % b + c);

            input.close();
        }
    }
}
