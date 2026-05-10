package Assignment2;
import java.util.*;
class convert{
    public String sentence(String str) {
        if (str.length() == 0) {
            System.out.println("String is empty");
        }
        String[] str2 = str.split(" ");
        String result ="";
        for (int i = 0; i < str2.length; i++) {
            String word = str2[i];
            String newWord = Character.toUpperCase(word.charAt(0)) + word.substring(1);
            result += newWord + " ";
        }
        return result;
    }
}
public class Question9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the sentence: ");
        String str = sc.nextLine();
        convert result = new convert();
        String ans = result.sentence(str);
        System.out.print("Title Case: " + ans);
    }
}
