package Assignment1;
import java.util.*;
public class Question_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        System.out.print("Enter the power : ");
        int p = sc.nextInt();
        int pow = 1;
        for (int i = 1; i <= p ; i++) {
            pow = pow*n;
        }
        System.out.print("The power is : " + pow);
    }
}
