import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] freq = new int[10];

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        while(num > 0) {
            int digit = num % 10;
            freq[digit]++;
            num = num / 10;
        }

        System.out.println("Digit Frequencies:");

        for(int i = 0; i < 10; i++) {
            if(freq[i] != 0) {
                System.out.println(i + " occurs " + freq[i] + " times");
            }
        }
    }
}