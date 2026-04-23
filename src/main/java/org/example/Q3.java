package org.example;

public class Q3 {
    class LargestCheck {
        public static void main(String[] args) {
            int a = 10, b = 20, c = 15;

            System.out.println("First largest? " + (a > b && a > c));
            System.out.println("Second largest? " + (b > a && b > c));
            System.out.println("Third largest? " + (c > a && c > b));
        }
    }
}