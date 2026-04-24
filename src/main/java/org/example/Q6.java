package org.example;

public class Q6 {
    class DiscountCalculation {
    public static void main(String[] args) {
        double fee = 125000;
        double discountPercent = 10;

        double discount = fee * discountPercent / 100;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount +
                " and final fee is INR " + finalFee);
    }
}
}
