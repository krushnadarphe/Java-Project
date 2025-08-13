package Package.Flight;
import Package.Booking.*;

import Package.Passenger.*;
import Package.Payment.*;
import java.util.*;

public class Flight {
	int flightNo;
	boolean seat=true;
	String Origin;
	String Destination;
	String Departure_Time;
	String Arrival_Time;
	boolean sitAvailable;
	String SeatNo;
	
	
	public Flight(String SeatNo,int flightNo,String Origin,String Destination,String Departure_Time,String Arrival_Time)
	{
		this.flightNo=flightNo;
		this.SeatNo=SeatNo;
		this.Origin=Origin;
		this.Destination=Destination;
		this.Departure_Time=Departure_Time;
		this.Arrival_Time=Arrival_Time;
		this.sitAvailable=true;
	
	}
	
	
	public void setSit(boolean seat)
	{
		this.seat=seat;
	}
	public boolean getSit()
	{
		return seat;
	}
	public int getFlightNo()
	{
		return flightNo;
	}
	public String getSeatNo()
	{
		return SeatNo;
		
	}
	public String  getDepartureTime()
	{
		return Departure_Time;
	}
	public String toString()
	{
		return "flightNo :-"+flightNo+ ", Seat No:-" +SeatNo+" , Origin:-"+Origin+", Destination:-"+Destination+", Departure Time:-"+Departure_Time+", Arrival Time:-"+Arrival_Time +" , Sit Available:-"+seat;
	}
	
	public void GetInfo()
	{
		System.out.println( "flightNo :-"+flightNo+ ", Seat No:-" +SeatNo+" , Origin:-"+Origin+", Destination:-"+Destination+", Departure Time:-"+Departure_Time+", Arrival Time:-"+Arrival_Time +" , Sit Available:-"+seat);
	}
	
	//Abstract methods.
	

}
class InternationalFlight extends Flight
{
	String FlightType;
	InternationalFlight(String SeatNo,int flightNo,String Origin,String Destination,String Departure_Time,String Arrival_Time,String FlightType)
	{
		super(SeatNo,flightNo,Origin,Destination,Departure_Time,Arrival_Time);
		this.FlightType=FlightType;
		
	}

}
class DomesticFlight extends Flight
{
	String FlightType;
	DomesticFlight(String SeatNo,int flightNo,String Origin,String Destination,String Departure_Time,String Arrival_Time,String FlightType)
	{
		super(SeatNo,flightNo,Origin,Destination,Departure_Time,Arrival_Time);
		this.FlightType=FlightType;
		
	}
	
}

