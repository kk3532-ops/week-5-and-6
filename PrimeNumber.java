import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num, i;
        boolean isPrime = true;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        if(num <= 1)
            isPrime = false;

        for(i = 2; i <= num/2; i++) {
            if(num % i == 0) {
                isPrime = false;
                break;
            }
        }

        if(isPrime)
            System.out.println(num + " is a Prime Number");
        else
            System.out.println(num + " is Not a Prime Number");

    }
}