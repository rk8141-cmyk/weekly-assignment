import java.util.Scanner;

class Q1{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = input.nextInt();

        System.out.println("Is the number divisible by 5? " + (number % 5 == 0));

        input.close();
    }
}
