package Assignment3.Question7.bookings;
import  Assignment3.Question7.flights.Flight;
import  Assignment3.Question7.hotels.Hotel;
public class Booking {
    public void Flight(Flight f){
        System.out.println("Flight Booked :");
        f.getDetails();
    }
    public void Hotel(Hotel h) {
        System.out.println("\nHotel Booked Successfully");
        h.getDetails();
    }
}
