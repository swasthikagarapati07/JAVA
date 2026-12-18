import java.util.Scanner;
class Matrix
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int m = obj.nextInt();
        System.out.println("Enter number of columns:");
        int n = obj.nextInt();
        int[][] a = new int[m][n];
        System.out.println("Enter matrix values:");
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                a[i][j] = obj.nextInt();
            }
        }
        System.out.println("Printing the matrix values:");
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                System.out.print(" " + a[i][j]);
            }
            System.out.println();
        }
        obj.close();
    }
}