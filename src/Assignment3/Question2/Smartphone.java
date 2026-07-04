package Assignment3.Question2;
public class Smartphone extends  Electronics {
    private String batteryLife;

    public Smartphone(String productName, int price, String warrantyPeriod, String batteryLife) {
        super(productName, price, warrantyPeriod);
        this.batteryLife = batteryLife;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Battery Life : "+ batteryLife);
    }

    public String getBatteryLife() {
        return batteryLife;
    }
    public void setBatteryLife(String batteryLife) {
        this.batteryLife = batteryLife;
    }
}
