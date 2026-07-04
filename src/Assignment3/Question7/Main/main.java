package Assignment3.Question7.Main;
import Assignment3.Question7.bookings.Booking;
import  Assignment3.Question7.flights.Flight;
import  Assignment3.Question7.hotels.Hotel;
public class main extends Booking {
    public static void main(String[] args) {
        Flight airline = new Flight("Airindia","IXB",5000);
        Hotel stay = new Hotel(2000,"Siliguri","Courtyard");
        Booking book = new Booking();
        book.Flight(airline);
        book.Hotel(stay);
    }
}