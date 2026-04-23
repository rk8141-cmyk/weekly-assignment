package org.example;

import java.util.Scanner;
public class Q2 {

    class SmallestCheck {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            int a = input.nextInt();
            int b = input.nextInt();
            int c = input.nextInt();

            System.out.println("Is first number smallest? " + (a < b && a < c));

            input.close();
        }
    }
}
