package Assignment3.Question3;
public class CreditCard extends Payment{

    public CreditCard(String transactionID, double amount) {
        super(transactionID, amount);
    }

    @Override
    void display() {
        double charge = amount * 0.02;
        double transactionFee = amount + charge;

        System.out.println("Transaction ID : " + transactionID);
        System.out.println("Total amount after Transaction fee : "+ transactionFee );
    }
}
