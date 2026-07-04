package Assignment3.Question1;
public class Car extends Vehicle{
    private String fuelType;

    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year);
        this.fuelType = fuelType;
    }

    @Override
    void display() {
        super.display();
        System.out.println("FuelType : " + fuelType);
    }
}
