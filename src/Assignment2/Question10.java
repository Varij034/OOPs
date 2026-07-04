package Assignment2;
import java.util.*;
class Domain {
    public String extract(String url) {
        if (url.length() == 0) {
            return "URL is empty";
        }
        if (url.startsWith("https://")) {
            url = url.substring(8);
        }
        if (url.startsWith("www.")) {
            url = url.substring(4);
        }
        int index = url.indexOf("/");
        if (index != -1) {
            url = url.substring(0, index);
        }
        return url;
    }
}

public class Question10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter URL: ");
        String url = sc.nextLine();
        Domain obj = new Domain();
        String ans = obj.extract(url);
        System.out.println("Domain: " + ans);
    }
}
