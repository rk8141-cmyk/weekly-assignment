package org.example;
import java.util.Scanner;
public class Q4 {

class NaturalSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        if (n > 0) {
            int sum = n * (n + 1) / 2;
            System.out.println("Sum = " + sum);
        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}

}