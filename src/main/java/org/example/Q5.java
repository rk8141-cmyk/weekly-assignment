package org.example;

public class Q5 {
    class PensDistribution {
    public static void main(String[] args) {
        int pens = 14;
        int students = 3;

        int perStudent = pens / students;
        int remaining = pens % students;

        System.out.println("The Pen Per Student is " + perStudent +
                " and remaining pens are " + remaining);
    }
}
}
