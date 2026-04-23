package org.example;

public class Q7 {
    class SpringSeason {
    public static void main(String[] args) {
        int month = 4, day = 15;

        if ((month == 3 && day >= 20) ||
                (month > 3 && month < 6) ||
                (month == 6 && day <= 20)) {
            System.out.println("Spring Season");
        } else {
            System.out.println("Not Spring");
        }
    }
}
}
