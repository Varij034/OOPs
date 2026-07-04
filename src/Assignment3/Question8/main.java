package Assignment3.Question8;

public class main {
    public static void main(String[] args) {
        Product myproduct = new Product("Laptop",5);
        try{
            myproduct.purchase(10);
        } catch (outOfStockException a){
            System.out.println("Order Failed");
            System.out.println(a.getMessage());
        }
    }
}
