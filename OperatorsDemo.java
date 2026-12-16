import java.util.Scanner;

public class OperatorsDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int a = sc.nextInt();

        System.out.print("Enter second integer: ");
        int b = sc.nextInt();

        System.out.println("Sum: " + (a + b) + ", Difference: " + (a - b));
        System.out.println("Product: " + (a * b) + ", Quotient: " + (b != 0 ? (a / b) : 0));
        System.out.println("a > b: " + (a > b) + ", a == b: " + (a == b));
        System.out.println("Both positive: " + (a > 0 && b > 0) + ", a > 0 or b > 0: " + (a > 0 || b > 0));

        int max = (a > b) ? a : b;
        System.out.println("Maximum value: " + max);

        sc.close();
    }
}