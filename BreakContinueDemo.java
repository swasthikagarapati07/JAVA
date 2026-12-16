public class BreakContinueDemo {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i == 17) {
                System.out.println("\nReached 17 - breaking out of loop.");
                break;
            }
            if (i % 3 == 0) {
                continue; // Skip multiples of 3
            }
            System.out.print(i + " ");
        }
    }
}