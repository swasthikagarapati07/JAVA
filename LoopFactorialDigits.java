import java.util.Scanner;
public class LoopFactorialDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        int temp = Math.abs(n);
        int digits = 0;
        do {
            digits++;
            temp /= 10;
        } while (temp > 0);

        System.out.println("Factorial of " + n + " is: " + factorial);
        System.out.println("Number of digits: " + digits);
        sc.close();
    }
}