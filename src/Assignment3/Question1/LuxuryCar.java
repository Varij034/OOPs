package Assignment3.Question1;
public class LuxuryCar extends Car {
    private String features;

    public LuxuryCar(String brand, String model, int year,String fuelType , String features ){
        super(brand, model, year,fuelType);
        this.features = features;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Features : "+ features);
    }
}
