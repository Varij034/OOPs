package Assignment1;
import java.util.*;
public class Question_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number for palindrome");
        int n = sc.nextInt();
        boolean palindrome = palindrome(n);
        if(palindrome){
            System.out.println("It is a palindrome number");
        }
        else {
            System.out.println("It is not a palindrome number");
        }
    }

    public static boolean palindrome(int n){
        int org = n;
        boolean ispal = false ;
        int i =0;
        int rev = 0;
        while (n > 0){
            int digits = n % 10;
            rev = rev * 10 + digits;
            n = n/ 10;
        }
        if (org == rev){
            return true;
        }
        else {
            return false;
        }
    }
}
