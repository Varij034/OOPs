package Assignment1;
import java.util.*;
public class Question_3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Prime and  fibonacci series :");
        int first = 0;
        int second = 1;
        int count = 0;
        for (int i = 1; count < 8; i++) {
            int third = first + second ;
            boolean isPrime = true;
            if (third < 2) {
                isPrime = false;
            } else {
                for (int j = 2; j * j <= third; j++) {
                    if (third % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }
            if (isPrime) {
                System.out.print(third + " ");
                count++;
            }
            first = second ;
            second = third ;
        }
    }
}
