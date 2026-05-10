package Assignment1;
import java.util.*;
public class Question_4 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the limit :");
        int n = sc.nextInt();
        int f1=0;
        int f2=1;
        int pow =2;
        for (int i = 1; i < n; i++) {
            if (i % 2 != 0) {
                System.out.println(f1);
                int f3 = f1 +f2 ;
                f1 = f2;
                f2 = f3;
            }
            else {
                System.out.println(pow);
                pow *= 2;
            }
        }
    }
}
