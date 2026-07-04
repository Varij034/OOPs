package Assignment3.Question5;
public class main {
    public static void main(String[] args) {
        OnlinePayment vnm = new OnlinePayment();
        vnm.payViaCard(50000);
        System.out.println();
        vnm.payViaUPI(10000);
    }
}
