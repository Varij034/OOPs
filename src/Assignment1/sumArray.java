package Assignment1;
import java.util.*;
public class sumArray
{
    public static int[][] Array()
    {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        System.out.println("Enter the elements in the array:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("The 3x3 matrix is:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("%4d", arr[i][j]);
            }
            System.out.println();
        }
        return arr;
    }

    public static int[] calc(int[][] arr)
    {
        int [] result = new int[3];

        for (int i = 0; i < 3 ; i++) {
            result[i] = arr[i][0] + arr[i][1] - arr[i][2];
        }
        return result ;
    }

    public static void main(String [] args)
    {
        int[][] matrix = Array();
        int[] result = calc(matrix);

        System.out.println("Result array:");
        for (int i = 0; i < 3; i++) {
            System.out.println(result[i]);
        }
    }
}
