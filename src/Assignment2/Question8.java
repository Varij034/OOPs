package Assignment2;
import java.util.*;
class longestWord{
    public String check(String str){
        if (str.length() == 0){
            System.out.println("String is empty");
        }
        String[] str2 = str.split(" ");
        String highest = str2[0];
        for (int i = 0; i < str2.length; i++) {
            if(str2[i].length() > highest.length()){
                highest = str2[i];
            }
        }
        return highest;
    }
}
public class Question8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the sentence: ");
        String str = sc.nextLine();
        longestWord word = new longestWord();
        String result = word.check(str);
        System.out.print("Longest Word: " + result);
    }
}
