package Assignment2;
import java.util.*;
class badwords{
    public String words(String str){
        String [] bad = {"ugly" ,"bad" , "stupid"};
        if(str.length() == 0){
            System.out.println("Empty comment");
        }
        String [] str2 = str.split(" ");
        for (int i = 0; i < str2.length; i++) {
            for (int j = 0; j < bad.length; j++) {
                if (str2[i].equalsIgnoreCase(bad[j])){
                    String stars = "";
                    for (int k = 0; k < str2[i].length(); k++) {
                        stars = stars + "*";
                    }
                    str2[i] = stars ;
                }
            }
        }
        String res = "";
        for (int i = 0; i < str2.length; i++) {
            res = res + str2[i] +" ";
        }
        return res;
    }
}
public class Question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the comment: ");
        String str = sc.nextLine();
        badwords check = new badwords();
        String ans = check.words(str);
        System.out.println("Filtered text: "+ ans);
    }
}
