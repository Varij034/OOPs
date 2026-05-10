package Assignment1;
import java.util.Scanner;
public class Question_1 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number to print fibonacci series :");
        int n = sc.nextInt();
        if (n < 0) return ;
        System.out.println("0 ");
        if (n == 0) return;
        System.out.println("1 ");
        int sum =0;
        int first = 0;
        int second = 1;
        for (int i = 3; i <= n; i++) {
            int third = first + second ;
            System.out.println(third);
            sum+=third;
            first = second ;
            second = third ;
        }
        System.out.println("The sum will be :"+ sum);
    }
}
