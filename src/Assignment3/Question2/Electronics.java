package Assignment3.Question2;
public class Electronics extends Product{
    private String warrantyPeriod;

    public Electronics(String productName , int price , String warrantyPeriod){
        super(productName,price);
        this.warrantyPeriod = warrantyPeriod;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Warranty Period : "+ warrantyPeriod);
    }

    public String getWarrantyPeriod(){
        return warrantyPeriod;
    }
    public void setWarrantyPeriod(){
        this.warrantyPeriod = warrantyPeriod;
    }
}
