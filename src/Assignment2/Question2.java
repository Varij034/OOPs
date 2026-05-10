package Assignment2;
import java.util.*;
class passwordchecker{
    int password(String str , int n){
        if (n <4) {
            return 0;
        }
        if(Character.isDigit(str.charAt(0))){
            return 0;
        }
        Boolean isDigit = false;
        Boolean isCapital = false;
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if(ch == ' ' || ch == '/'){
                return 0;
            }
            if (Character.isDigit(ch)){
                isDigit = true;
            }
            if (Character.isUpperCase(ch)){
                isCapital = true;
            }
        }
        if (isDigit && isCapital){
            return 1;
        }
        return 0;
    }
}
public class Question2 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.print("Enter the password :");
        String str = sc.nextLine();
        passwordchecker pass = new passwordchecker();
        int result = pass.password(str , str.length());
        System.out.println(result);
    }
}
