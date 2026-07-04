package Assignment3.Question7.hotels;
public class Hotel {
    private String hotelName;
    private String location;
    private double price;

    public Hotel(double price, String location, String hotelName) {
        this.price = price;
        this.location = location;
        this.hotelName = hotelName;
    }

    public void getDetails(){
        System.out.println("Hotel Name is: " + hotelName);
        System.out.println("Location is: " + location);
        System.out.println("Price is: " + price);
    }
}
