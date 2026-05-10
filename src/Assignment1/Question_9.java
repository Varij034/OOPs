package Assignment1;
import java.util.Scanner;
public class Question_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();
        double sum = 0;
        int fact = 1;
        for(int i = 1; i <= n; i++){
            fact = fact * i;
            sum = sum + (1.0 / fact);
        }

        System.out.println("Sum of series = " + sum);
    }
}
