package Assignment2;
import java.util.Scanner;
class Uniquecharacters{
    public Boolean characters(String str){
        if (str.length() == 0){
            System.out.println("String is empty");
        }
        int count = 0;
        Boolean isunique = false ;
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j < str.length(); j++) {
                if(str.charAt(i) == str.charAt(j)){
                    return false;
                }
            }
        }
        return true;
    }
}
public class Question7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string");
        String str = sc.nextLine();
        Uniquecharacters uni = new Uniquecharacters();
        boolean ans = uni.characters(str);
        if(ans){
            System.out.println("It is unique");
        }
        else {
            System.out.println("String contains duplicate characters.");
        }
    }
}