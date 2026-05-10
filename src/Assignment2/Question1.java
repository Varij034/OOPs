package Assignment2;
import java.util.*;
class prefixfinder{
    public String Commonprefix(String[] str){
        if(str.length == 0){
            return "";
        }
        String prefix = str[0];
        for (int i = 0; i < str.length; i++) {
            while (str[i].indexOf(prefix) != 0){
                prefix = prefix.substring(0,prefix.length()-1);
                if (prefix.isEmpty()){
                    return "";
                }
            }
        }
        return prefix;
    }
}
public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of strings");
        int n = sc.nextInt();
        sc.nextLine();
        String[] str = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter string number "+ (i + 1) + " :");
            str[i] = sc.nextLine();
        }
        prefixfinder pre = new prefixfinder();
        String resul = pre.Commonprefix(str);
        System.out.println("Longest Common Prefix: " + resul);
    }
}
