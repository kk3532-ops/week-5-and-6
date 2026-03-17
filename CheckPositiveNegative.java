// Program Name: CheckPositiveNegative
// This program stores 10 numbers in an array and checks
// whether each number is positive, negative, or zero.

import java.util.Scanner;

public class CheckPositiveNegative {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Declare array to store 10 numbers
        int[] numbers = new int[10];

        // Input values from user
        System.out.println("Enter 10 integers:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
        }

        // Check each number
        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > 0) {
                System.out.println(numbers[i] + " is Positive");
            }

            else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is Negative");
            }

            else {
                System.out.println(numbers[i] + " is Zero");
            }
        }

        sc.close();
    }
}