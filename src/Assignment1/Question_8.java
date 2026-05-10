package Assignment1;
import java.util.*;
public class Question_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number:");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number:");
        int num2 = sc.nextInt();
        int gcd = 1;
        if(num1 < num2){
            int n3 = num1;
            num1 = num2;
            num2 = n3;
        }
        for (int i = num2; i >= 1 ; i--) {
            if (num2 % i == 0 && num1 % i == 0) {
                gcd = i;
                System.out.println("The GCD is :"+ i);
                break;
            }
        }
    }
}
