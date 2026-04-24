package org.example;

public class Q6 {
    class Power {
    public static void main(String[] args) {
        int n = 2, p = 3;
        int result = 1;

        for (int i = 1; i <= p; i++) {
            result *= n;
        }

        System.out.println(result);
    }
}
}
