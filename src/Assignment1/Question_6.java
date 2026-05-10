package Assignment1;
import java.util.*;
public class Question_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number for factorial :\n");
        int n = sc.nextInt();
        int fact = 1;
        for (int i = 1; i <= n ; i++) {
            fact*=i;
        }
        System.out.print("The factorial of the number is :\n" + fact);
    }
}
