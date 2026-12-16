public class MatrixAddition {
    public static void main(String[] args) {
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int[][] b = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };

        int[][] sumMatrix = new int[3][3];

        System.out.println("Sum Matrix:");
        for (int i = 0; i < 3; i++) {
            int rowSum = 0;
            for (int j = 0; j < 3; j++) {
                sumMatrix[i][j] = a[i][j] + b[i][j];
                rowSum += sumMatrix[i][j];
                System.out.print(sumMatrix[i][j] + "\t");
            }
            System.out.println("| Row " + (i + 1) + " Sum = " + rowSum);
        }
    }
}