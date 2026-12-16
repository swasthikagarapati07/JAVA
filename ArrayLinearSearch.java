import java.util.Scanner;
public class ArrayLinearSearch {
    public static void main(String[] args) {
        int[] arr = {4, 8, 15, 8, 23, 42, 8, 16};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter element to search: ");
        int target = sc.nextInt();

        int count = 0;
        System.out.print("Found at indices: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.print(i + " ");
                count++;
            }
        }

        if (count == 0) {
            System.out.println("None (Element not found).");
        } else {
            System.out.println("\nTotal occurrences: " + count);
        }
        sc.close();
    }
}