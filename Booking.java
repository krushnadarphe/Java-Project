package Package.Booking;
import Package.Flight.*;
import Package.Passenger.*;
import Package.Payment.*;
import java.util.*;

public class Booking {
	static int bookingID=101;
	
	double price;
	private Passenger passenger;
	private Flight flight;
	Booking booking;

	
	public Booking( Passenger passenger,Flight flight,double price)
	{
		this.passenger=passenger;
		this.flight=flight;
		this.price=price;
		bookingID++;
		
	}
	public int getbookingID()
	{
		return bookingID;
	}

	public double getPrice()
	{
		return price;
	}
	
	public String getDetails()
	{
		return "Booking of "+flight.getFlightNo()+ "for passenger "+passenger.getName(); 
	}
	public String toString()
	{
		return "BookingId:-"+ bookingID+", price :-"+price;
	}

}
