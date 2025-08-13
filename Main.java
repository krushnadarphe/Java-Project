package Pakage.Main;
import Package.Booking.*;
import Package.Flight.*;
import Package.Passenger.*;
import Package.Payment.*;
import java.util.*;

public class Main {
	
	Set<Passenger>passengers;
	Map<String , Flight>flights;
	Set<Booking>bookings;
	
	
	
	Main()
	{
		passengers=new HashSet<>();
		flights=new HashMap<>();
		bookings=new HashSet<>();
	}
	public void RegisterPassenger(String id,String name,int age, String passport_no ,String email)
	{
		passengers.add(new Passenger(id,name,age,passport_no,email));
		System.out.println("Passenger Regisered successfully :-"+name);
	}
	public void AddFlight(String seatNo,int no ,String origin ,String dest ,String departure,String arrival)
	{
		flights.put(seatNo, new Flight(seatNo,no ,origin ,dest ,departure,arrival));
	
		System.out.println("Flight details are added Successfully");
	}
	public void displayFlightDetail()
	{
		System.out.println("Showing ALL Flight Details ;-");
		System.out.println();
		for(Flight flight:flights.values())
		{
			System.out.println(flight);
			System.out.println();
		}
	}
	public void displayPassengerDetails()
	{
		System.out.println("Showing ALL Paasenger Details ;-");
		System.out.println();
		for(Passenger passenger :passengers)
		{
			System.out.println(passenger);
			System.out.println();
		}
	}
	
	public void FixedBooking(String passengerName ,String SeatNo,int flightNo ,double price)
	{
		Passenger passenger=findPassengerName(passengerName);
		Flight flight =findSeatNo(flights,SeatNo, flightNo);
		
		if(passenger!=null && flight!=null && flight.getSit())
		{
			
			bookings.add(new Booking(passenger ,flight,price));
			passenger.ADDBookingtoHistory("Passenger Name-" +passengerName +"Having flight "+flightNo);
			flight.setSit(false);
			System.out.println("Passenger has successfully booked a sit in flight " +flightNo+ " having "+ SeatNo+ " with price "+ price);
			System.out.println("Flight details booked by passenger named:- "+passengerName+ " = ");
			flight.GetInfo();
			
			
		}
		else
		{
			System.out.println("sorry , Seat Already Booked!!!!");
		}
		
	}
	
	public Passenger findPassengerName(String passengerName)
	{
		for(Passenger p:passengers)
		{
			if(p.getName().equalsIgnoreCase(passengerName))
			{
			return p;
			}
		}
		return null;
	}
	public Flight findSeatNo(Map<String ,Flight>flights,String seat,int flightNo)
	{
		for(Flight flight:flights.values())
		{
			System.out.println(flight.getSeatNo());
			if(flight.getSeatNo().equals(seat))
			{
				return flight;
			}
		}
		return null;
			
	} 
	public void BookingHistory()
	{
		System.out.println("Showing ALL booking Details ;-");
		System.out.println();
		
		for(Booking booking  :bookings)
		{
			System.out.println(booking);
			System.out.println();
		}
	}
	
	
	
	 public static void main(String args[])
	 {
		 Main Airline=new Main();
		 Scanner sc=new Scanner(System.in);
		 while(true)
		 {
			 System.out.println();
			 System.out.println("---------Airline Flight Booking System----------");
			 System.out.println("1.Register Passenger");
			 System.out.println("2.Add Flights");
			 System.out.println("3.view Flight Details");
			 System.out.println("4.view Paasenger Details");
			 System.out.println("5.Booking the flight");
			 System.out.println("6.Booked flight history");
			 System.out.println("7.Flight Confirmation");
			 System.out.println("8.View Ticket");
			 System.out.println("9.Exit");
			 
			 System.out.println("choose the option");
			 int ch=sc.nextInt();
			 sc.nextLine();
			 
			 switch(ch)
			 {
			 case 1: System.out.println("Enter the passenger Name:-");
			         String name=sc.nextLine();
			         System.out.println("Enter the passenger ID:-");
			         String id=sc.nextLine();
			         System.out.println("Enter the passenger Email:-");
			         String email=sc.nextLine();
			         System.out.println("Enter the passenger Age:-");
			         int age=sc.nextInt();
			         sc.nextLine();
			         System.out.println("Enter the passenger PassportNo:-");
			         String passport_no=sc.nextLine();
			         Airline.RegisterPassenger(id,name,age,passport_no,email);
			         System.out.println();
			         break;
			         
			 case 2: System.out.println("Enter Flight Number:-");
			         int no=sc.nextInt();
			         sc.nextLine();
			         System.out.println("Enter Seat Number:-");
			         String seatNo=sc.nextLine();
			         System.out.println("Enter Flight Origin:-");
			         String origin=sc.nextLine();
			         System.out.println("Enter Flight Destination:-");
			         String dest=sc.nextLine();
			         System.out.println("Enter Flight DepartureTime:-");
			         String departure=sc.nextLine();
			         System.out.println("Enter Flight ArrivalTime:-");
			         String arrival=sc.nextLine();
			         Airline.AddFlight(seatNo ,no,origin ,dest ,departure,arrival);
			         System.out.println();
			         break;
			         
			 case 3: //view the flight details available or not
				     Airline.displayFlightDetail();
				     break;
				     
			 case 4:   Airline.displayPassengerDetails();
		               break;
				     
			 case 5: System.out.println("Enter the passenger Name:-");
			         String Name=sc.nextLine();
			         System.out.println("Enter the Flight No:-");
			         int No=sc.nextInt();
			         sc.nextLine();
			         System.out.println("Enter the seat No:-");
			         String seatt=sc.nextLine();
			        
			         System.out.println("Enter the price:");
			         double price=sc.nextDouble();
			         Airline.FixedBooking(Name,seatt ,No ,price);
			         System.out.println();
			         break;
			         
			 case 6: Airline.BookingHistory();
			         break;
			         
			
			         
			         
			       
			 }
		 }
	 }
	
	

}
