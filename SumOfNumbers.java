// Program Name: SumOfNumbers
// This program stores numbers entered by the user and finds the total sum

import java.util.Scanner;

public class SumOfNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[10];
        int sum = 0;

        // Input numbers
        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
        }

        // Calculate sum
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }

        // Display sum
        System.out.println("Total Sum = " + sum);

        sc.close();
    }
}