package Assignment2;
import java.util.*;
class anagram{
    boolean checker(String s , String t){
        if (s.length() != t.length()){
            return false;
        }
        char [] a = s.toCharArray();
        char [] b = t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]){
                return false;
            }
        }
        return true;
    }
}
public class Question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first string :");
        String s = sc.nextLine();
        System.out.print("Enter the second string :");
        String t = sc.nextLine();
        anagram check = new anagram();
        boolean result = check.checker(s,t);
        System.out.println(result);
    }
}
