public class BitwiseAssignmentDemo {
    public static void main(String[] args) {
        int x = 12; // binary: 1100
        int y = 10; // binary: 1010

        System.out.println("x & y : " + (x & y));  // 8 (1000)
        System.out.println("x | y : " + (x | y));  // 14 (1110)
        System.out.println("x ^ y : " + (x ^ y));  // 6 (0110)
        System.out.println("x << 1 : " + (x << 1)); // 24
        System.out.println("x >> 1 : " + (x >> 1)); // 6

        int total = 50;
        total += 25; // total = 75
        total *= 2;  // total = 150

        System.out.println("Updated total: " + total);
    }
}