package Assignment3.Question3;
public class OPS {
    public static void main(String[] args) {
        CreditCard SBI = new CreditCard("TRNS01234",100000);
        Paypal ElonMusk = new Paypal("TRANSID012345",100000);
        SBI.display();
        System.out.println();
        ElonMusk.display();
    }
}
