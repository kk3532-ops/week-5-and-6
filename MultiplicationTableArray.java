// Program Name: MultiplicationTableArray
// This program prints multiplication table of a number using array

import java.util.Scanner;

public class MultiplicationTableArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number;
        int[] table = new int[10];

        // Input number
        System.out.print("Enter a number: ");
        number = sc.nextInt();

        // Store multiplication results in array
        for (int i = 0; i < table.length; i++) {
            table[i] = number * (i + 1);
        }

        // Display results
        System.out.println("Multiplication Table of " + number);

        for (int i = 0; i < table.length; i++) {
            System.out.println(number + " x " + (i + 1) + " = " + table[i]);
        }

        sc.close();
    }
}