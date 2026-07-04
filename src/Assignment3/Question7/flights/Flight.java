package Assignment3.Question7.flights;
public class Flight {
    private String flightNumber;
    private String destiantion;
    private double price;

    public Flight(String flightNumber, String destiantion, double price) {
        this.flightNumber = flightNumber;
        this.destiantion = destiantion;
        this.price = price;
    }

    public void getDetails(){
        System.out.println("Flight Number is: " + flightNumber);
        System.out.println("Destination is: " + destiantion);
        System.out.println("Price is: " + price);

    }
}
