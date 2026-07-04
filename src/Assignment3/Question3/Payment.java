package Assignment3.Question3;
abstract class Payment {
    String transactionID;
    double amount;

    public Payment(String transactionID, double amount) {
        this.transactionID = transactionID;
        this.amount = amount;
    }

    abstract void display();
}
