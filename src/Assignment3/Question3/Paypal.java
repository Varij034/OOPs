package Assignment3.Question3;
public class Paypal extends Payment {

    public Paypal(String transactionID, double amount) {
        super(transactionID, amount);
    }

    @Override
    void display() {
        double charge = amount * 0.03;
        double transactionFee = amount + charge;

        System.out.println("Transaction ID : " + transactionID);
        System.out.println("Total amount after Transaction fee : "+ transactionFee );
    }

}
