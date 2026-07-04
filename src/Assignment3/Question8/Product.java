package Assignment3.Question8;
public class Product {
    String name ;
    int stock;

    public Product(String name , int stock ){
        this.name=name;
        this.stock=stock;
    }

    public void purchase(int quantity) throws outOfStockException{
        if(quantity > stock){
            throw new outOfStockException("Product is out of Stock");
        }
    }
}
