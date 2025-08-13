package Package.Passenger;
import Package.Booking.*;
import Package.Flight.*;
import Package.Payment.*;
import java.util.*;

public class Passenger {
	
	String passenger_ID;
	String passenger_Name;
	int age;
	String passport_No;
	String Email;
	
	Set<String>bookingHistory;
	
	
	public Passenger(String passenger_ID ,String passenger_Name,int age,String passport_No,String Email)
	{
		this.passenger_ID=passenger_ID;
		this.passenger_Name=passenger_Name;
		this.age=age;
		this.passport_No=passport_No;
		this.Email=Email;	
		bookingHistory=new HashSet<>();
	}
	public String getID()
	{
		return passenger_ID;
	}
	public String getName()
	{
		return passenger_Name;
	}
	public void getPassengerINFO()
	{
		System.out.println("Passenger ID:-"+passenger_ID +" ," +"Passenger Name:-"+passenger_Name +","+"Age :-"+age+","+"Passport Number:-"+passport_No+"," +"Email ID"+Email);
		
	}
	public String toString()
	{
		return "Passenger ID:-"+passenger_ID +" ," +"Passenger Name:-"+passenger_Name +","+"Age :-"+age+","+"Passport Number:-"+passport_No+"," +"Email ID"+Email;
		
	}
	public void ADDBookingtoHistory(String BookingDetails)
	{
		bookingHistory.add(BookingDetails);
	}
	public void viewBookingHistory()
	{
		for(String b:bookingHistory)
		{
			System.out.println(b);
		}
	}
	
	

}
class Business_passenger extends Passenger
{
	String Type;
	Business_passenger(String passenger_ID ,String passenger_Name,int age,String passport_No,String Email ,String Type)
	{
		super(passenger_ID ,passenger_Name,age,passport_No ,Email);
		this.Type=Type;
		
	}
	
}

class Economic_passenger extends Passenger
{
	String Type;
	Economic_passenger(String passenger_ID ,String passenger_Name,int age,String passport_No,String Email ,String Type)
	{
		super(passenger_ID ,passenger_Name,age,passport_No ,Email);
		this.Type=Type;
		
	}
	
}
