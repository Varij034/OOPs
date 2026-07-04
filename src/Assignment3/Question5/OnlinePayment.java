package Assignment3.Question5;
public class OnlinePayment implements UPIPayment , CardPayment {
    public void payViaUPI(double amount) {
        System.out.println("UPI Payment Successful");
        System.out.println("Amount Paid: Rs. " + amount);
    }
    public void payViaCard(double amount) {
        System.out.println("Card Payment Successful");
        System.out.println("Amount Paid: Rs. " + amount);
    }
}
