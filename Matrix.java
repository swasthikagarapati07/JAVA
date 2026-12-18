import java.util.Scanner;
class Matrix
{
    public static void main(String[] args)
    {
        int[][] a = new int[3][3];
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter 9 values:");
        for(int i = 0; i < a.length; i++)
        {
            for(int j = 0; j < a[i].length; j++)
            {
                a[i][j] = obj.nextInt();
            }
        }
        System.out.println("Printing the matrix values:");
        for(int i = 0; i < a.length; i++)
        {
            for(int j = 0; j < a[i].length; j++)
            {
                System.out.print(" " + a[i][j]);
            }
            System.out.println();
        }
        obj.close();
    }
}